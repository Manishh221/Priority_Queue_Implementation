package com.example.serviceImpl;

import com.example.Message;
import com.example.QueueService;
import com.example.httpClient.RedisHttpClient;

public class RedisQueueServiceImpl implements QueueService {
  private final RedisHttpClient redisHttpClient;

  public RedisQueueServiceImpl(RedisHttpClient redisHttpClient) {
    this.redisHttpClient = redisHttpClient;
  }

  @Override
  public void push(String queueName, String msgBody) {
    redisHttpClient.callRedisApi("lpush/" + queueName, msgBody);
  }

  @Override
  public Message pull(String queueName) {

    String response = redisHttpClient.callRedisApi("rpop/" + queueName, null);

    if (response == null || response.contains("null")) {
      return null;
    }
    return new Message(response);
  }

  @Override
  public void delete(String queueName, String receiptId) {}

  public void deleteQueue(String queueName) {
    redisHttpClient.callRedisApi("del/" + queueName, null);
  }
}
