package org.example.exercises;

public class SumOfNumbers {
    public static void main(String[] args) {
        int num = 574123;
        int sum = 0;

        if(num < 0){
            System.out.println("Not a valid number");
            return;
        }

        while( num != 0) {
            int rem = num % 10;
            sum = sum + rem;
            num /= 10;
        }

        System.out.println("Sum of numbers is: " + sum);
    }
}
