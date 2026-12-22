package org.example.exercises;

public class CheckNumberIsPrime {
    public static void main(String[] args) {
        int num = 10;
        boolean isPrimeNumber = true;

        if(num <= 1) {
            isPrimeNumber = false;
        } else {
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrimeNumber = false;
                    break;
                }
            }
        }

        System.out.println(isPrimeNumber);
    }
}
