package org.example.programs.loops;

public class WhileLoopWithContinue {
    public static void main(String[] args) {
        int i = 10;

        int num = 5;

        while (i >= 1) {
            if(i == num) {
                System.out.println("Skip this number");
                i--;
                continue;
            }

            System.out.println(i);
            i--;
        }
    }
}
