package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        var point1 = new Point(31, 47);
        var point2 = new Point(31, 47);

        System.out.println(point1.equals(point2));

        System.out.println(point1.hashCode());
        System.out.println(point2.hashCode());
    }
}
