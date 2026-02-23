package com.example;

import com.example.constant.PriorityLevel;
import com.example.model.PriorityInternalMessage;
import com.example.serviceImpl.InMemoryPriorityQueueServiceImpl;

public class PriorityQueueTempMain {

  public static void main(String[] args) throws InterruptedException {

    InMemoryPriorityQueueServiceImpl inMemoryPriorityQueueService =
        new InMemoryPriorityQueueServiceImpl();

    String queueName = "priorityTest";

    inMemoryPriorityQueueService.push(queueName, "High Priority 01", PriorityLevel.HIGH.getValue());
    inMemoryPriorityQueueService.push(queueName, "Low Priority", PriorityLevel.LOW.getValue());
    inMemoryPriorityQueueService.push(
        queueName, "Medium Priority 01", PriorityLevel.MEDIUM.getValue());
    inMemoryPriorityQueueService.push(
        queueName, "Medium Priority 02", PriorityLevel.MEDIUM.getValue());
    inMemoryPriorityQueueService.push(queueName, "High Priority 02", PriorityLevel.HIGH.getValue());

    System.out.println("Pulling messages in order...");

    PriorityInternalMessage msg;

    while ((msg = inMemoryPriorityQueueService.pull(queueName)) != null) {
      System.out.println("Received: " + msg);
      Thread.sleep(1000);
    }
  }
}
