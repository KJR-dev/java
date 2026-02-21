package com.jitendrabuzz.corejava.constructor;

public class Person {
    private String name;
    private int age;

    public Person() {
        System.out.println("I am default constructor");
    }

    public Person(String name) {
        this.name = name;
        System.out.println("I am parameterize constructor with name " + name);
    }

    public Person(int age) {
        System.out.println("I am parameterize constructor with age " + age);
    }

    public Person(String name, int age) {
        System.out.println("I am parameterize constructor with name and age " + name + " " + age);
    }
}
