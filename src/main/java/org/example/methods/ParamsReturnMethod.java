package org.example.methods;

public class ParamsReturnMethod {
    // method is block of code which is used to perform specific task
    // method can be reuse whenever it requires instead of writing same code repeatedly
    // a, b are parameters which are declared in method definition
    static int subtract(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        int result = subtract(70, 50); // these are arguments means actual values passed when calling the method

        System.out.println(result);
    }
}
