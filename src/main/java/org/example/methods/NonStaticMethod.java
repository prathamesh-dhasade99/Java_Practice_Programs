package org.example.methods;

public class NonStaticMethod {
    void display() {
        System.out.println("Non static method");
    }

    public static void main(String[] args) {
        // Requires to create object first then we can call
        // It means it belongs to object
        NonStaticMethod nonStaticMethod = new NonStaticMethod();

        nonStaticMethod.display();
    }
}
