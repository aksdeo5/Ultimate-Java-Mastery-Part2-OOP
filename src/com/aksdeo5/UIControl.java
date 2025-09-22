package com.aksdeo5;

public class UIControl {
  private boolean isDisabled;

  public UIControl(boolean isDisabled) {
    System.out.println("UIControl");
    this.isDisabled = isDisabled;
  }

  public void enable() {
    isDisabled = false;
  }

  public void disable() {
    isDisabled = true;
  }

  public boolean isDisabled() {
    return isDisabled;
  }
}
