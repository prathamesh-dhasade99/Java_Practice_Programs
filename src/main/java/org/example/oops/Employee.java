package org.example.oops;

public class Employee {
    public String name;
    public int employeeId;
    public double salary;

    public void getEmployeeDetails() {
        System.out.println("Name: " + name);
        System.out.println("Employee Id: " + employeeId);
        System.out.println("Salary: " + salary);
    }
}

class EmployeeMain {
    public static void main(String[] args) {
        Employee employee1 = new Employee();
        employee1.name = "Prathamesh";
        employee1.employeeId = 111;
        employee1.salary = 35000;

        employee1.getEmployeeDetails();

        Employee employee2 = new Employee();
        employee2.name = "Ganesh";
        employee2.employeeId = 222;
        employee2.salary = 40000;

        employee2.getEmployeeDetails();
    }
}
