package org.example.exercises;

public class FibonacciSeries {
    public static void main(String[] args) {
        int num = 10;
        long first = 0, second = 1;
        long next = 0;

        for(int i = 1; i <= num; i++) {
            System.out.print(first + " ");
            next = first + second;
            first = second;
            second = next;
        }
    }
}
