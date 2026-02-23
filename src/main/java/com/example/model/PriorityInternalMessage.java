package com.example.model;

import java.util.concurrent.atomic.AtomicLong;

public class PriorityInternalMessage implements Comparable<PriorityInternalMessage> {

  private static final AtomicLong sequenceGenerator = new AtomicLong(0);

  public String body;
  public String receiptId;
  public int priority;
  public long createdAt;
  public long visibleFrom;
  public int attempts;
  private long sequenceNumber;

  public PriorityInternalMessage(String body, int priority) {
    this.body = body;
    this.priority = priority;
    this.createdAt = System.currentTimeMillis();
    this.visibleFrom = 0;
    this.attempts = 0;
    this.sequenceNumber = sequenceGenerator.getAndIncrement();
  }

  public PriorityInternalMessage() {}

  public boolean isVisible(long now) {
    return now >= visibleFrom;
  }

  public String getBody() {
    return body;
  }

  public void setBody(String body) {
    this.body = body;
  }

  public String getReceiptId() {
    return receiptId;
  }

  public void setReceiptId(String receiptId) {
    this.receiptId = receiptId;
  }

  public int getPriority() {
    return priority;
  }

  public void setPriority(int priority) {
    this.priority = priority;
  }

  public long getCreatedAt() {
    return createdAt;
  }

  public void setCreatedAt(long createdAt) {
    this.createdAt = createdAt;
  }

  public long getVisibleFrom() {
    return visibleFrom;
  }

  public void setVisibleFrom(long visibleFrom) {
    this.visibleFrom = visibleFrom;
  }

  public int getAttempts() {
    return attempts;
  }

  public void setAttempts(int attempts) {
    this.attempts = attempts;
  }

  @Override
  public String toString() {
    return "InternalMessage{"
        + "body='"
        + body
        + '\''
        + ", receiptId='"
        + receiptId
        + '\''
        + ", priority="
        + priority
        + ", attempts="
        + attempts
        + '}';
  }

  @Override
  public int compareTo(PriorityInternalMessage other) {

    if (this.getVisibleFrom() != other.getVisibleFrom()) {
      return Long.compare(this.getVisibleFrom(), other.getVisibleFrom());
    }

    if (this.priority != other.priority) {
      return Integer.compare(other.priority, this.priority);
    }

    return Long.compare(this.sequenceNumber, other.sequenceNumber);
  }
}
