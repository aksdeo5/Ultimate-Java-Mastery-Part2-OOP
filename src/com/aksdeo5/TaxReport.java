package com.aksdeo5;

public class TaxReport {
  private TaxCalculator calculator;

  public void show() {
    double tax = calculator.calculateTax();
    System.out.println(tax);
  }

}
