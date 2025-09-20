package com.aksdeo5.projects.mc;

public class Mortgage {

  private int principal;
  private float anualRatePercent;
  private byte periodInYears;

  public Mortgage(int principal, float anualRatePercent, byte periodInYears) {
    this.principal = principal;
    this.anualRatePercent = anualRatePercent;
    this.periodInYears = periodInYears;
  }

  public double getMonthlyInstallment() {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)

    // Mortgage Payment calculation formula
    double installment = p * ((r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1));

    return installment;
  }

  public double getBalance(short numberOfInstallmentsPaid) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)
    final short i = numberOfInstallmentsPaid;

    // Remaining Loan BLance calculation formula
    double balance = p * (Math.pow(1 + r, n) - Math.pow(1 + r, i)) / (Math.pow(1 + r, n) - 1);

    return balance;
  }

  public byte getPeriodInYears() {
    return periodInYears;
  }

  public double[] getBalances() {
    double[] balances = new double[periodInYears * 12];
    for (short installment = 1; installment <= periodInYears * 12; installment++)
      balances[installment - 1] = getBalance(installment);

    return balances;
  }

}
