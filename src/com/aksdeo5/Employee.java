package com.aksdeo5;

public class Employee {
  private static int numberOfInstancesCreated;

  private int baseSalry;
  private int hourlyRate;

  public Employee(int baseSalry, int hourlyRate) {
    setBaseSalry(baseSalry);
    setHourlyRate(hourlyRate);

    numberOfInstancesCreated++;
  }

  public Employee(int baseSalry) {
    this(baseSalry, 0);
  }

  public int calculateWage(int extraHours) {
    return baseSalry + (hourlyRate * extraHours);
  }

  public int calculateWage() {
    return calculateWage(0);
  }

  private void setBaseSalry(int baseSalry) {
    if (baseSalry <= 0)
      throw new IllegalArgumentException("Base salary cannot be zero or less.");

    this.baseSalry = baseSalry;
  }

  private void setHourlyRate(int hourlyRate) {
    if (hourlyRate < 0)
      throw new IllegalArgumentException("Hourly rate cannot be zero or less.");

    this.hourlyRate = hourlyRate;
  }

  public static void printNumberOfInstancesCreated() {
    System.out.println(numberOfInstancesCreated);
  }

}
