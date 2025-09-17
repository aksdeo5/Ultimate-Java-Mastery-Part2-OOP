package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        int baseSalry = 50_000;
        int extraHours = 10;
        int hourlyRate = 20;

        int wage = calculateWage(baseSalry, extraHours, hourlyRate);

        System.out.println(wage);
    }

    public static int calculateWage(int baseSalry, int extraHours, int hourlyRate) {
        return baseSalry + (hourlyRate * extraHours);
    }
}
