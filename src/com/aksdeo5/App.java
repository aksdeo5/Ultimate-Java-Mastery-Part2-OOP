package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        Employee employee1 = new Employee(10_000);
        Employee employee2 = new Employee(10_000, 20);

        Employee.printNumberOfInstancesCreated();
    }
}
