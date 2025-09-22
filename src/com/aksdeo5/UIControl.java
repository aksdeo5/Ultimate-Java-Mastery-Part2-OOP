package com.aksdeo5;

public class UIControl {
  private boolean isDisabled;

  public void enable() {
    isDisabled = false;
  }

  public void disable() {
    isDisabled = true;
  }

  public boolean isDisabled() {
    return isDisabled;
  }

  public void render() {
  }
}
