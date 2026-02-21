package com.jitendrabuzz.corejava.accessmodifiers;

public class Employee {
    private int empId;
    private String name;
    private double salary;

    public void setEmployee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }

    public void getEmployee() {
        System.out.println("Employee id is " + empId);
        System.out.println("Employee name is " + name);
        System.out.println("Employee salary is " + salary);
    }
}
