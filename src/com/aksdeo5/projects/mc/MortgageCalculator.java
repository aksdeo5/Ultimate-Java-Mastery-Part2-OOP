package com.aksdeo5.projects.mc;

public class MortgageCalculator {

  public static void run() {
    int principal = (int) Console.promptUser("Principal", 1_000, 1_000_000);
    float anualRatePercent = (float) Console.promptUser("Rate (Annual %)", 1, 30);
    byte periodInYears = (byte) Console.promptUser("Period (Years)", 1, 30);
    System.out.println();

    Console.printMortgageDetails(principal, anualRatePercent, periodInYears);
  }

  public static double calculateInstallment(int principal, float anualRatePercent, byte periodInYears) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)

    // Mortgage Payment calculation formula
    double installment = p * ((r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1));

    return installment;
  }

  public static double calculateBalance(int principal, float anualRatePercent, byte periodInYears,
      short numberOfInstallmentsPaid) {
    final int p = principal; // Principal
    final float r = anualRatePercent / 12 / 100; // Monthly rate (Not percent)
    final short n = (short) (periodInYears * 12); // Periods in months (Total number of payments)
    final short i = numberOfInstallmentsPaid;

    // Remaining Loan BLance calculation formula
    double balance = p * (Math.pow(1 + r, n) - Math.pow(1 + r, i)) / (Math.pow(1 + r, n) - 1);

    return balance;
  }

}
