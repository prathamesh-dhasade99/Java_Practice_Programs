package org.example.programs.operators;

public class IncDecOperators {
    public static void main(String[] args) {
        int a = 59;

        System.out.println("Pre increment: " +  (++a)); // First increments then uses the value
        System.out.println("Pre decrement: " +  (--a)); // First decrement then uses the value

        a = 34;
        System.out.println(++a + a++);
        System.out.println("Assigned new value to a: " + a);
        System.out.println("Post increment: " +  (a++)); // First uses the value then increment
        System.out.println("Post decrement: " +  (a--)); // First uses the value then decrement
    }
}
