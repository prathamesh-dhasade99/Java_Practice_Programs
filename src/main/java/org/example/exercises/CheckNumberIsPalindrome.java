package org.example.exercises;

public class CheckNumberIsPalindrome {
    public static void main(String[] args) {
        int originalNumber = 123;
        int num = originalNumber;
        int reversedNumber = 0;

        if (num < 0) {
            System.out.println("Number is invalid");
        }

        while(num != 0) {
            int rem = num % 10;
            reversedNumber = reversedNumber * 10 + rem;
            num /= 10;
        }

        System.out.println(originalNumber);
        System.out.println(reversedNumber);

        if(originalNumber == reversedNumber) {
            System.out.println("Number is palindrome");
        } else {
            System.out.println("Number is not palindrome");
        }
    }
}
