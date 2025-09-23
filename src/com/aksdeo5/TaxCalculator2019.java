package com.aksdeo5;

public class TaxCalculator2019 implements TaxCalculator {
  private int taxableIncome;

  public TaxCalculator2019(int taxableIncome) {
    this.taxableIncome = taxableIncome;
  }

  @Override
  public double calculateTax() {
    return taxableIncome * 0.4;
  }
}
