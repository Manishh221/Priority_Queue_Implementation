package com.example.serviceImpl;

import com.example.Message;
import com.example.QueueService;
import com.example.httpClient.RedisHttpClient;

public class RedisQueueServiceImpl implements QueueService {

  RedisHttpClient redisHttpClient = new RedisHttpClient();

  @Override
  public void push(String queueUrl, String msgBody) {
    redisHttpClient.callRedisApi("lpush/" + queueUrl, msgBody);
  }

  @Override
  public Message pull(String queueUrl) {

    String response = redisHttpClient.callRedisApi("rpop/" + queueUrl, null);

    if (response == null || response.contains("null")) {
      return null;
    }

    return new Message(response);
  }

  @Override
  public void delete(String queueUrl, String receiptId) {}
}
