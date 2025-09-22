package com.aksdeo5;

public class DerivedClassInSamePackage extends ClassInSamePackage {
  public void demo() {
    this.publicMethod();
    // this.privateMethod();
    this.protectedMethod();
    this.defaultMethod();
  }
}
