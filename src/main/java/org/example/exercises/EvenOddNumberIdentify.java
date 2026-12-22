package org.example.exercises;

public class EvenOddNumberIdentify {
    static String findEvenOrOdd(int num) {
        if(num <=0) {
            return "Not belongs to even or odd";
        }

        if(num % 2 == 0) {
            return "Even";
        } else {
            return "Odd";
        }
    }
    public static void main(String[] args) {
        String result = findEvenOrOdd(0);

        System.out.println(result);
    }
}
