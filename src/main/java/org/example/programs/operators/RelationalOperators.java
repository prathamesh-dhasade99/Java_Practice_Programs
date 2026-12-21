package org.example.programs.operators;

public class RelationalOperators {
    public static void main(String[] args) {
        // used to compare two values
        int a = 2;
        int b = 4;

        // Equal to
        if(a == b) {
            System.out.println("Both values are equal");
        }
        // Not equal to
        else if (a != b) {
            System.out.println("Both values are not equal");
        }
        // Greater than
        else if (a > b) {
            System.out.println("a is greater than b");
        }
        // Less than
        else if (a < b) {
            System.out.println("a is less than b");
        }
        // Greater than or equal to
        else if (a >= b) {
            System.out.println("a is greater than or equal to b");
        }
        // Less than or equal to
        else if (a <= b) {
            System.out.println("a is less then or equal to b");
        } else {
            System.out.println("invalid values of a and b");
        }
    }
}
