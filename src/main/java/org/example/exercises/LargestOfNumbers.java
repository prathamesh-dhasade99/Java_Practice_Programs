package org.example.exercises;

public class LargestOfNumbers {
    public static void main(String[] args) {
        int a = 5, b = 8, c = 9;
        int largest;

        if(a >= b && a >= c) {
            largest = a;
        } else if(b >= a && b >= c) {
            largest = b;
        } else {
            largest = c;
        }

        System.out.println("Largest number is: " + largest);
    }
}
