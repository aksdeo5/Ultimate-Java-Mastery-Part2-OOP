package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        var calculator = new TaxCalculator2019(100_000);
        var report = new TaxReport();
        report.show(calculator);

        report.show(new TaxCalculator2023());
    }
}
