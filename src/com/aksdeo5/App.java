package com.aksdeo5;

public class App {
    public static void main(String[] args) throws Exception {
        var control = new UIControl(false);
        var textBox = new TextBox();

        show(textBox);
    }

    public static void show(UIControl control) {
        if (control instanceof TextBox) {
            var textBox = (TextBox) control;
            textBox.setText("text");
        }
        System.out.println(control);
    }
}
