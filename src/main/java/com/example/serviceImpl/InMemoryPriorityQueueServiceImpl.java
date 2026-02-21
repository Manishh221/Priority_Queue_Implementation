package com.example.serviceImpl;

import com.example.Message;
import com.example.QueueService;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.TimeUnit;

public class InMemoryPriorityQueueServiceImpl implements QueueService {
  private final Map<String, PriorityBlockingQueue<InternalMessage>> queues;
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

    this.visibilityTimeout = Integer.parseInt(confInfo.getProperty("visibilityTimeout", "30"));
  }

  @Override
  public void push(String queueUrl, String msgBody) {
    push(queueUrl, msgBody, 0);
  }

  public void push(String queueUrl, String msgBody, int priority) {
    queues.computeIfAbsent(queueUrl, k -> new PriorityBlockingQueue<>());

    queues.get(queueUrl).add(new InternalMessage(msgBody, priority));
  }

  @Override
  public Message pull(String queueUrl) {
    PriorityBlockingQueue<InternalMessage> queue = queues.get(queueUrl);
    if (queue == null) return null;

    long nowTime = now();

    for (InternalMessage msg : queue) {
      if (msg.isVisible(nowTime)) {

        msg.receiptId = UUID.randomUUID().toString();
        msg.attempts++;
        msg.visibleFrom = nowTime + TimeUnit.SECONDS.toMillis(visibilityTimeout);

        return new Message(msg.body, msg.receiptId);
      }
    }

    return null;
  }

  @Override
  public void delete(String queueUrl, String receiptId) {
    PriorityBlockingQueue<InternalMessage> queue = queues.get(queueUrl);
    if (queue == null) return;

    long nowTime = now();

    queue.removeIf(msg -> !msg.isVisible(nowTime) && receiptId.equals(msg.receiptId));
  }

  long now() {
    return System.currentTimeMillis();
  }

  private static class InternalMessage implements Comparable<InternalMessage> {

    String body;
    String receiptId;
    int priority;
    long createdAt;
    long visibleFrom;
    int attempts;

    InternalMessage(String body, int priority) {
      this.body = body;
      this.priority = priority;
      this.createdAt = System.currentTimeMillis();
      this.visibleFrom = 0;
      this.attempts = 0;
    }

    boolean isVisible(long now) {
      return now >= visibleFrom;
    }

    @Override
    public int compareTo(InternalMessage other) {

      if (this.priority != other.priority) {
        return Integer.compare(other.priority, this.priority);
      }
      return Long.compare(this.createdAt, other.createdAt);
    }
  }
}
