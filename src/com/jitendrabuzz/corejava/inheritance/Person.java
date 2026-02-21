package com.jitendrabuzz.corejava.inheritance;

public class Person {
    private String name;
    private int age;

    protected String getName() {
        return name;
    }

    protected void setName(String name) {
        this.name = name;
    }

    protected int getAge() {
        return age;
    }

    protected void setAge(int age) {
        this.age = age;
    }
}

class Employee extends Person {
    private double salary;

    public void input(String name, int age, double salary) {
        setName(name);
        setAge(age);
        this.salary = salary;
    }

    public void display() {
        System.out.println("Name " + getName());
        System.out.println("age " + getAge());
        System.out.println("salary " + salary);
    }
}
