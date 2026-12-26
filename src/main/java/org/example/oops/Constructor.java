package org.example.oops;

public class Constructor {
    private String name;
    private int employeeId;
    private double salary;

    public Constructor(String name, int employeeId, double salary) {
        this.name = name;
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

class ConstructorMain {
    public static void main(String[] args) {
        Constructor c1 = new Constructor("Prathamesh", 111, 35000.0);
        c1.displayDetails();

        Constructor c2 = new Constructor("Ganesh", 222, 40000.0);
        c2.displayDetails();
    }
}
