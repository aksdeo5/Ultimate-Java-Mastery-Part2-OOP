package com.aksdeo5;

public class TaxReport {
  private TaxCalculator2019 calculator;

  public TaxReport() {
    calculator = new TaxCalculator2019(100_000);
  }

  public void show() {
    double tax = calculator.calculateTax();
    System.out.println(tax);
  }

}
