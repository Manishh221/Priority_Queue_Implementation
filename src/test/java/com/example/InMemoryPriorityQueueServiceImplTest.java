package com.example;

import static org.junit.jupiter.api.Assertions.*;

import com.example.constant.PriorityLevel;
import com.example.model.PriorityInternalMessage;
import com.example.serviceImpl.InMemoryPriorityQueueServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class InMemoryPriorityQueueServiceImplTest {

  private InMemoryPriorityQueueServiceImpl service;

  @BeforeEach
  void setup() {
    service = new InMemoryPriorityQueueServiceImpl();
  }

  @Test
  void testPushAndPull() {
    service.push("queue1", "hello", PriorityLevel.LOW.getValue());

    PriorityInternalMessage msg = service.pull("queue1");

    assertNotNull(msg);
    assertEquals("hello", msg.getBody());
    assertEquals(1, msg.getAttempts());
    assertNotNull(msg.getReceiptId());
  }

  @Test
  void testPullFromEmptyQueue() {
    PriorityInternalMessage msg = service.pull("queueX");
    assertNull(msg);
  }

  @Test
  void testPriorityOrdering() {
    service.push("queue1", "low", 5);
    service.push("queue1", "high", 1);

    PriorityInternalMessage first = service.pull("queue1");

    assertEquals("high", first.getBody());
  }

  @Test
  void testDeleteMessage() {
    service.push("queue1", "deleteMe", 1);

    PriorityInternalMessage msg = service.pull("queue1");

    service.delete("queue1", msg.getReceiptId());

    PriorityInternalMessage afterDelete = service.pull("queue1");

    assertNull(afterDelete);
  }

  @Test
  void testVisibilityTimeout() throws InterruptedException {
    service.push("queue1", "msg1", 1);

    PriorityInternalMessage msg1 = service.pull("queue1");
    assertNotNull(msg1);

    PriorityInternalMessage msg2 = service.pull("queue1");
    assertNull(msg2);

    Thread.sleep(10500);

    PriorityInternalMessage msg3 = service.pull("queue1");
    assertNotNull(msg3);
  }
}
