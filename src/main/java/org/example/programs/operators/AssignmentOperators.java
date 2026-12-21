package org.example.programs.operators;

public class AssignmentOperators {
    public static void main(String[] args) {
    // used to assign or update values
        int a = 12;
        int b = 8;

        System.out.println(a = 40);
        System.out.println(a += b); // similar like a = a + b
        System.out.println(a -= b); // similar like a = a - b
        System.out.println(a *= b); // similar like a = a * b
        System.out.println(a /= b); // similar like a = a / b
    }
}
