package org.example.oops.inheritance;

public class Employee {
    private String name;
    private int employeeId;
    private double salary;

    public Employee(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Salary: " + salary);
    }

    public void work() {
        System.out.println("Employee work");
    }
}
