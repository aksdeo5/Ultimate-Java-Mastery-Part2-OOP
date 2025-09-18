package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee = new Employee();
        employee.setBaseSalry(50_000);
        employee.setHourlyRate(20);

        int wage = employee.calculateWage(10);
        System.out.println(wage);
    }
}
