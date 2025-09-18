package com.aksdeo5;

public class Employee {
  private int baseSalry;
  private int hourlyRate;

  public int calculateWage(int extraHours) {
    logCalculationActivity();
    return baseSalry + (hourlyRate * extraHours);
  }

  private void logCalculationActivity() {
    System.out.println("Logged calculation activity.");
  }

  public int getBaseSalry() {
    return baseSalry;
  }

  public void setBaseSalry(int baseSalry) {
    if (baseSalry <= 0)
      throw new IllegalArgumentException("Base salary cannot be zero or less.");

    this.baseSalry = baseSalry;
  }

  public int getHourlyRate() {
    return hourlyRate;
  }

  public void setHourlyRate(int hourlyRate) {
    if (hourlyRate <= 0)
      throw new IllegalArgumentException("Hourly rate cannot be zero or less.");

    this.hourlyRate = hourlyRate;
  }

}
