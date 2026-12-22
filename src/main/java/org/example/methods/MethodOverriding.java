package org.example.methods;

public class MethodOverriding {
    void show() {
        System.out.println("Parent method");
    }
}

class Child extends MethodOverriding {
    // it happens when child class implementing same method from parent class
    /* method overriding happens when a child class provides its own implementation of a method
    inherited from its parent class */
    @Override
    void show() {
        System.out.println("Child method");
    }

    public static void main(String[] args) {
        Child child = new Child();
        child.show();
    }
}