package com.aksdeo5;

public class TextBox extends UIControl {
  private String text;

  @Override
  public String toString() {
    return text;
  }

  public void setText(String text) {
    this.text = text;
  }

  public void clear() {
    text = "";
  }

  @Override
  public void render() {
    System.out.println("Render TextBox");
  }
}
