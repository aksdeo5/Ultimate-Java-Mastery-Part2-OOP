package com.aksdeo5;

public class Employee {
  public int baseSalry;
  public int hourlyRate;

  public int calculateWage(int extraHours) {
    return baseSalry + (hourlyRate * extraHours);
  }
}
