package com.example.constant;

public enum PriorityLevel {
  LOW(1),
  MEDIUM(3),
  HIGH(5);

  private final int value;

  PriorityLevel(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
