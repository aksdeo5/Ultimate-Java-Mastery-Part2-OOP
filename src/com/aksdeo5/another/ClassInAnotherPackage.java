package com.aksdeo5.another;

public class ClassInAnotherPackage {
  public void publicMethod() {
    System.out.println("Public Method");
  }

  @SuppressWarnings("unused")
  private void privateMethod() {
    System.out.println("Private Method");
  }

  protected void protectedMethod() {
    System.out.println("Protected Method");
  }

  void defaultMethod() {
    System.out.println("Default Method");
  }

}
