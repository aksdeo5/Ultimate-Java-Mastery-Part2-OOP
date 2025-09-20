package com.aksdeo5.projects.mc;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Scanner;

public class Console {
  private static Scanner scanner = new Scanner(System.in);

  public static double promptUser(String prompt, double min, double max) {
    double value;
    while (true) {
      System.out.print(String.format("%s: ", prompt));
      value = Double.parseDouble(scanner.nextLine());
      if (value >= min && value <= max)
        break;
      System.out.println(String.format("Enter a number between %s and %s", min, max));
    }
    return value;
  }

  public static void printMortgageDetails(int principal, float anualRatePercent, byte periodInYears) {
    double installment = MortgageCalculator.calculateInstallment(principal, anualRatePercent, periodInYears);
    System.out.println("MORTGAGE");
    System.out.println("--------");
    System.out.println(String.format("Installment: %s",
        NumberFormat.getCurrencyInstance(Locale.US).format(installment)));
    System.out.println();

    Console.printBalanceSummary(principal, anualRatePercent, periodInYears);
  }

  public static void printBalanceSummary(int principal, float anualRatePercent, byte periodInYears) {
    System.out.println("BALANCE SUMMARY");
    System.out.println("---------------");
    for (short i = 1; i <= periodInYears * 12; i++) {
      double balance = MortgageCalculator.calculateBalance(principal, anualRatePercent, periodInYears, i);
      System.out.println(NumberFormat.getCurrencyInstance(Locale.US).format(balance));
    }
    System.out.println();
  }

}
