package org.example.methods;

public class NoParamsReturnMethod {
    static int getNumber() {
        return 50;
    }

    public static void main(String[] args) {
        int actualNumber = getNumber();

        System.out.println(actualNumber);
    }
}
