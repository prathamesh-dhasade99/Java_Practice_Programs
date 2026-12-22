package org.example.programs.loops;

public class ForLoopWithBreak {
    public static void main(String[] args) {
        int num = 3;

        for(int i = 1; i <= 5; i++) {
            if(i == num) {
                System.out.println("Found number");
                break;
            }

            System.out.println(i);
        }
    }
}
