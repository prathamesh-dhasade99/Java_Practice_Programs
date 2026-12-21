package org.example.programs.conditionalStatement;

public class SwitchStatement {
    public static void main(String[] args) {
        int browser = 2;

        switch(browser){
            case 1:
                System.out.println("chrome");
                break;

            case 2:
                System.out.println("edge");
                break;

            case 3:
                System.out.println("firefox");
                break;

            default:
                System.out.println("Invalid browser");
        }
    }
}
