package com.example;

import com.example.constant.PriorityLevel;
import com.example.model.PriorityInternalMessage;
import com.example.serviceImpl.InMemoryPriorityQueueServiceImpl;

public class PriorityQueueTempMain {

  public static void main(String[] args) throws InterruptedException {

    InMemoryPriorityQueueServiceImpl inMemoryPriorityQueueService =
        new InMemoryPriorityQueueServiceImpl();

    String queueName = "priorityTest";

    inMemoryPriorityQueueService.push(queueName, "Low Priority 01", PriorityLevel.LOW.getValue());
    inMemoryPriorityQueueService.push(queueName, "High Priority", PriorityLevel.HIGH.getValue());
    inMemoryPriorityQueueService.push(
        queueName, "Medium Priority", PriorityLevel.MEDIUM.getValue());
    inMemoryPriorityQueueService.push(queueName, "Low Priority 02", PriorityLevel.LOW.getValue());
    inMemoryPriorityQueueService.push(queueName, "Low Priority 03", PriorityLevel.LOW.getValue());

    System.out.println("Pulling messages in order...");

    PriorityInternalMessage msg;

    while ((msg = inMemoryPriorityQueueService.pull(queueName)) != null) {
      System.out.println("Received: " + msg);
      Thread.sleep(1000);
    }
  }
}
