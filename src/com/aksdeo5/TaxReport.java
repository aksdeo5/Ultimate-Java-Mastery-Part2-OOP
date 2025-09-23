package com.aksdeo5;

public class TaxReport {

  public void show(TaxCalculator calculator) {
    double tax = calculator.calculateTax();
    System.out.println(tax);
  }

}
