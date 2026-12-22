package org.example.methods;

public class MethodOverloading {
    // In method overloading for each methods parameters changed and name remains same
    static int add(int a, int b) {
        return a + b;
    }

    static int add(int a, int b, int c) {
        return a + b + c;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {
        System.out.println(add(10, 20));
        System.out.println(add(41, 58, 67));
        System.out.println(add(5.99, 6.01));
    }
}
