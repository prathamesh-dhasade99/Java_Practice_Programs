package org.example.methods;

public class StaticMethod {
    static void show() {
        System.out.println("Static method");
    }
}

class Demo {
    public static void main(String[] args) {
        // No need to create object
        // Belongs to class only
        // We can call directly with class name
        StaticMethod.show();
    }
}
