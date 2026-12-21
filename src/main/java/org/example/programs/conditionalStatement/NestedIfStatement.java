package org.example.programs.conditionalStatement;

public class NestedIfStatement {
    public static void main(String[] args) {
        String username = "admin";
        String password = "12345";

        if (username.equalsIgnoreCase("admin")) {
            if(password.equalsIgnoreCase("12345")) {
                System.out.println("Login Successful");
            } else {
                System.out.println("Invalid password");
            }
        } else {
            System.out.println("Invalid username");
        }
    }
}
