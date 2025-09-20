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

  public static void printMortgageDetails(Mortgage mortgage) {
    double installment = mortgage.getMonthlyInstallment();
    System.out.println("MORTGAGE");
    System.out.println("--------");
    System.out.println(String.format("Installment: %s",
        NumberFormat.getCurrencyInstance(Locale.US).format(installment)));
    System.out.println();

    printBalanceSummary(mortgage);
  }

  private static void printBalanceSummary(Mortgage mortgage) {
    System.out.println("BALANCE SUMMARY");
    System.out.println("---------------");
    for (short i = 1; i <= mortgage.getPeriodInYears() * 12; i++) {
      double balance = mortgage.getBalance(i);
      System.out.println(NumberFormat.getCurrencyInstance(Locale.US).format(balance));
    }
    System.out.println();
  }

}
