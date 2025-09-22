package com.aksdeo5;

import com.aksdeo5.another.ClassInAnotherPackage;

public class AccessModifiersDemo {

  public static void run() {
    var classInSamePackage = new ClassInSamePackage();
    classInSamePackage.publicMethod();
    // classInSamePackage.privateMethod();
    classInSamePackage.protectedMethod();
    classInSamePackage.defaultMethod();

    var classInAnotherPackage = new ClassInAnotherPackage();
    classInAnotherPackage.publicMethod();
    // classInAnotherPackage.privateMethod();
    // classInAnotherPackage.protectedMethod();
    // classInAnotherPackage.defaultMethod();
  }

}
