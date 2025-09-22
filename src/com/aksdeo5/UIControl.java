package com.aksdeo5;

public abstract class UIControl {
  private boolean isDisabled;

  public final void enable() {
    isDisabled = false;
  }

  public void disable() {
    isDisabled = true;
  }

  public boolean isDisabled() {
    return isDisabled;
  }

  public abstract void render();
}
