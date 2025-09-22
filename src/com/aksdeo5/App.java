package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        var control = new TextBox();

        // Own method
        control.setText("text");

        // Base class method
        control.disable();

        System.out.println(control.isDisabled());
    }
}
