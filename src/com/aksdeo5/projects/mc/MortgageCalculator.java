package com.aksdeo5.projects.mc;

public class MortgageCalculator {

  public static void run() {
    int principal = (int) Console.promptUser("Principal", 1_000, 1_000_000);
    float anualRatePercent = (float) Console.promptUser("Rate (Annual %)", 1, 30);
    byte periodInYears = (byte) Console.promptUser("Period (Years)", 1, 30);
    System.out.println();

    Mortgage mortgage = new Mortgage(principal, anualRatePercent, periodInYears);

    Console.printMortgageDetails(mortgage);
  }

}
