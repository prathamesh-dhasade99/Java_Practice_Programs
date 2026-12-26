package org.example.oops;

public class Encapsulation {
    private String name;
    private int employeeId;
    private double salary;

    // Getters
    public String getName() {
        return name;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public double getSalary() {
        return salary;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public void setSalary(double salary) {
        if(salary > 0) {
            this.salary = salary;
        } else {
            System.out.println("Invalid salary");
        }
    }
}

class EncapsulationMain {
    public static void main(String[] args) {
        Encapsulation e1 = new Encapsulation();
        e1.setName("Prathamesh");
        String firstEmployeeName = e1.getName();
        System.out.println("First employee name: " + firstEmployeeName);

        e1.setEmployeeId(111);
        int firstEmployeeId = e1.getEmployeeId();
        System.out.println("First employee Id: " + firstEmployeeId);

        e1.setSalary(35000.0);
        double firstEmployeeSalary = e1.getSalary();
        System.out.println("First employee salary: " + firstEmployeeSalary);

        Encapsulation e2 = new Encapsulation();
        e2.setName("Ganesh");
        String secondEmployeeName = e2.getName();
        System.out.println("Second employee name: " + secondEmployeeName);

        e2.setEmployeeId(222);
        int secondEmployeeId = e2.getEmployeeId();
        System.out.println("Second employee Id: " + secondEmployeeId);

        e2.setSalary(40000.0);
        double secondEmployeeSalary = e2.getSalary();
        System.out.println("Second employee salary: " + secondEmployeeSalary);

        // Invalid salary test
        Encapsulation e3 = new Encapsulation();
        e3.setSalary(-1452.0);

        double thirdEmployeeSalary = e3.getSalary();
        System.out.println("Third employee salary: " + thirdEmployeeSalary);
    }
}
