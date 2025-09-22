package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        var box1 = new TextBox();
        var box2 = box1;
        var box3 = new TextBox();

        System.out.println(box1.hashCode());
        System.out.println(box2.hashCode());
        System.out.println(box3.hashCode());

        System.out.println(box1.equals(box2));
        System.out.println(box1.equals(box3));

        System.out.println(box1.toString());
        System.out.println(box2.toString());
        System.out.println(box3.toString());

        System.out.println(box1.toString());
        System.out.println(box2.toString());
        System.out.println(box3.toString());
    }
}
