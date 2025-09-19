package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee(10_000, 20);
        int wage = employee.calculateWage(10);
        System.out.println(wage);
    }
}
