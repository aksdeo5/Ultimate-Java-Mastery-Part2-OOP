package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee();
        employee.baseSalry = 50_000;
        employee.hourlyRate = 20;

        int wage = employee.calculateWage(10);
        System.out.println(wage);
    }
}
