package com.example;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.example.httpClient.RedisHttpClient;
import com.example.serviceImpl.RedisQueueServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class RedisQueueServiceImplTest {

  @Mock private RedisHttpClient redisHttpClient;

  private RedisQueueServiceImpl redisQueueService;

  @BeforeEach
  void setup() {
    MockitoAnnotations.openMocks(this);
    redisQueueService = new RedisQueueServiceImpl(redisHttpClient);
  }

  @Test
  void testPush() {
    redisQueueService.push("queue1", "hello");

    verify(redisHttpClient).callRedisApi("lpush/queue1", "hello");
  }

  @Test
  void testPullSuccess() {
    when(redisHttpClient.callRedisApi("rpop/queue1", null)).thenReturn("message-data");

    Message msg = redisQueueService.pull("queue1");

    assertNotNull(msg);
    assertEquals("message-data", msg.getBody());
  }

  @Test
  void testPullReturnsNullWhenEmpty() {
    when(redisHttpClient.callRedisApi("rpop/queue1", null)).thenReturn(null);

    Message msg = redisQueueService.pull("queue1");

    assertNull(msg);
  }

  @Test
  void testDeleteQueue() {
    redisQueueService.deleteQueue("queue1");

    verify(redisHttpClient).callRedisApi("del/queue1", null);
  }
}
