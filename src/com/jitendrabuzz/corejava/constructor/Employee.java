package com.jitendrabuzz.corejava.constructor;

import java.util.Scanner;

public class Employee {
    private int empId;
    private String name;
    private double salary;
    private static int objectCount;

    private static int generatedEmpId() {
        return objectCount++;
    }

    public Employee() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Employee name");
        name = sc.nextLine();
        System.out.println("Enter Employee Salary");
        salary = sc.nextDouble();
        empId = generatedEmpId();
        System.out.println("Employee1 name " + name);
        System.out.println("Employee1 age " + salary);
    }

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
        empId = generatedEmpId();
        System.out.println("Employee2 name " + name);
        System.out.println("Employee2 age " + salary);
    }
}
