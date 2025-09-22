package com.aksdeo5.another;

import com.aksdeo5.ClassInSamePackage;

public class DerivedClassInAnotherPackage extends ClassInSamePackage {
  public void demo() {
    this.publicMethod();
    // this.privateMethod();
    this.protectedMethod();
    // this.defaultMethod();
  }
}
