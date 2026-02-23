package com.example.serviceImpl;

import com.example.model.PriorityInternalMessage;
import com.example.service.PriorityQueueService;
import java.io.IOException;
import java.io.InputStream;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public class InMemoryPriorityQueueServiceImpl implements PriorityQueueService {
  private final Map<String, PriorityBlockingQueue<PriorityInternalMessage>> queues;
  private long visibilityTimeout;

  public InMemoryPriorityQueueServiceImpl() {
    this.queues = new ConcurrentHashMap<>();

    String propFileName = "config.properties";
    Properties confInfo = new Properties();

    try (InputStream inStream = getClass().getClassLoader().getResourceAsStream(propFileName)) {
      if (inStream != null) {
        confInfo.load(inStream);
      }
    } catch (IOException e) {
      e.printStackTrace();
    }

    this.visibilityTimeout = Integer.parseInt(confInfo.getProperty("visibilityTimeout", "10"));
  }

  @Override
  public void push(String queueUrl, String msgBody, int priority) {
    queues.computeIfAbsent(queueUrl, k -> new PriorityBlockingQueue<>());
    queues.get(queueUrl).add(new PriorityInternalMessage(msgBody, priority));
  }

  @Override
  public PriorityInternalMessage pull(String queueUrl) {
    PriorityBlockingQueue<PriorityInternalMessage> queue = queues.get(queueUrl);
    if (queue == null) return null;

    long nowTime = now();

    while (true) {

      PriorityInternalMessage msg = queue.peek();
      if (msg == null) {
        return null;
      }

      if (!msg.isVisible(nowTime)) {
        return null;
      }

      queue.poll();

      msg.setAttempts(msg.getAttempts() + 1);
      msg.setReceiptId(UUID.randomUUID().toString());
      msg.setVisibleFrom(nowTime + TimeUnit.SECONDS.toMillis(visibilityTimeout));

      queue.offer(msg);

      return msg;
    }
  }

  @Override
  public void delete(String queueUrl, String receiptId) {
    PriorityBlockingQueue<PriorityInternalMessage> queue = queues.get(queueUrl);
    if (queue == null) return;

    long nowTime = now();

    queue.removeIf(
        msg ->
            !msg.isVisible(nowTime) && receiptId.equals(msg.receiptId) && msg.getAttempts() >= 1);
  }

  long now() {
    return System.currentTimeMillis();
  }
}
