package org.example.oops.inheritance;

public class Developer extends Employee{
    private String programmingLanguage;

    public Developer(String name, int employeeId, double salary, String programmingLanguage) {
        super(name, employeeId, salary);
        this.programmingLanguage = programmingLanguage;
    }

    @Override
    public void work() {
        System.out.println("Developer is writing code");
    }

    public void display() {
        super.displayDetails();
        System.out.println("Programming Language: " + programmingLanguage);
    }

    public static void main(String[] args) {
        Developer dev = new Developer("Prathamesh", 111, 35000.0, "Java");
        dev.display();
        dev.work();
    }
}
