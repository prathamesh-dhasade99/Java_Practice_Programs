package org.example.exercises;

public class ReverseNumber {
    static int reverseNumber(int num) {
        if(num == 0) {
            return num;
        }

        int result = 0;

        while(num != 0) {
            int rem = num % 10;
            result = result * 10 + rem;
            num /= 10;
        }

        return result;
    }

    public static void main(String[] args) {
        System.out.println(reverseNumber(0));
    }
}
