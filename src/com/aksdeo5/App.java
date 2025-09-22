package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        UIControl[] controls = { new TextBox(), new CheckBox() };
        for (var control : controls)
            control.render();
    }
}
