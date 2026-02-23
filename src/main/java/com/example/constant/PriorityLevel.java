package com.example.constant;

public enum PriorityLevel {
  LOW(5),
  MEDIUM(3),
  HIGH(1);

  private final int value;

  PriorityLevel(int value) {
    this.value = value;
  }

  public int getValue() {
    return value;
  }
}
