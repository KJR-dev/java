package com.jitendrabuzz.corejava.accessmodifiers;

public class Person {
    private String name;
    private int age;

    public void setPerson(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void getPerson() {
        System.out.println("Person name is " + name);
        System.out.println("Person age is " + age);
    }
}
