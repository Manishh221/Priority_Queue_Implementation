package com.example;

import com.example.constant.PriorityLevel;
import com.example.serviceImpl.InMemoryPriorityQueueServiceImpl;

public class PriorityQueueTempMain {

  public static void main(String[] args) throws InterruptedException {

    InMemoryPriorityQueueServiceImpl inMemoryPriorityQueueService =
        new InMemoryPriorityQueueServiceImpl();

    String queueName = "priorityTest";

    inMemoryPriorityQueueService.push(queueName, "Low Priority 01", PriorityLevel.LOW.getValue());
    inMemoryPriorityQueueService.push(queueName, "High Priority", PriorityLevel.MEDIUM.getValue());
    inMemoryPriorityQueueService.push(queueName, "Medium Priority", PriorityLevel.LOW.getValue());
    inMemoryPriorityQueueService.push(queueName, "Low Priority 02", PriorityLevel.HIGH.getValue());

    System.out.println("Pulling messages in order...");

    Message msg;

    while ((msg = inMemoryPriorityQueueService.pull(queueName)) != null) {
      System.out.println("Received: " + msg.getBody());
    }

    //    checking the queue after 5 seconds should return null.

    Thread.sleep(5000);

    System.out.println();
    if (inMemoryPriorityQueueService.pull(queueName) == null) {
      System.out.println("checked data after 5 seconds it is null:  ");
    }

    // checking queue after 31 secs should return data.

    System.out.println("checking data after 31 seconds:");
    Thread.sleep(31000);

    while ((msg = inMemoryPriorityQueueService.pull(queueName)) != null) {
      System.out.println("Received: " + msg.getBody());
    }

    inMemoryPriorityQueueService.delete(queueName, "test");

    if (inMemoryPriorityQueueService.pull(queueName) == null) {

      System.out.println("Queue deleted:");
    }
  }
}
