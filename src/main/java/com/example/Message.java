package com.example;

public class Message {
  /** How many times this message has been delivered. */
  private int attempts;

  /** Visible from time */
  private long visibleFrom;

  /** An identifier associated with the act of receiving the message. */
  private String receiptId;

  private String msgBody;

  public Message(String msgBody) {
    this.msgBody = msgBody;
  }

  public Message(String msgBody, String receiptId) {
    this.msgBody = msgBody;
    this.receiptId = receiptId;
  }

  public Message(int attempts, long visibleFrom, String receiptId, String msgBody) {
    this.attempts = attempts;
    this.visibleFrom = visibleFrom;
    this.receiptId = receiptId;
    this.msgBody = msgBody;
  }

  public Message() {}

  public void setAttempts(int attempts) {
    this.attempts = attempts;
  }

  public long getVisibleFrom() {
    return visibleFrom;
  }

  public String getMsgBody() {
    return msgBody;
  }

  public void setMsgBody(String msgBody) {
    this.msgBody = msgBody;
  }

  public String getReceiptId() {
    return this.receiptId;
  }

  public void setReceiptId(String receiptId) {
    this.receiptId = receiptId;
  }

  public void setVisibleFrom(long visibleFrom) {
    this.visibleFrom = visibleFrom;
  }

  /*
  public boolean isVisible() {
  	return visibleFrom < System.currentTimeMillis();
  }*/

  public boolean isVisibleAt(long instant) {
    return visibleFrom < instant;
  }

  public String getBody() {
    return msgBody;
  }

  public int getAttempts() {
    return attempts;
  }

  public void incrementAttempts() {
    this.attempts++;
  }

  @Override
  public String toString() {
    return "Message{" + "msgBody='" + msgBody + '\'' + '}';
  }
}
