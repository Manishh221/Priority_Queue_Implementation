package com.example.service;

import com.example.model.PriorityInternalMessage;

public interface PriorityQueueService {

  void push(String queueUrl, String msgBody, int priority);

  PriorityInternalMessage pull(String queueUrl);

  void delete(String queueUrl, String receiptId);
}
