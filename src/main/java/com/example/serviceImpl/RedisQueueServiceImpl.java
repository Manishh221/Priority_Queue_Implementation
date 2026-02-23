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

  public void deleteQueue(String queueUrl) {
    redisHttpClient.callRedisApi("del/" + queueUrl, null);
  }
}
