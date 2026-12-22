package org.example.exercises;

public class FactorialOfNumber {
    static int factorial(int num) {
        if(num < 0){
            return -1;
        }

        int result = 1;

        for(int i = 1; i <= num; i++) {
            result = result * i;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(factorial(0));
    }
}
