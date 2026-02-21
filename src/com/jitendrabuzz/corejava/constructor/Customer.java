package com.jitendrabuzz.corejava.constructor;

public class Customer {
    private int id, mobile;
    private String name, email;

    public Customer() {
        id = 101;
        mobile = 797802015;
        name = "Jitendra Sahoo";
        email = "Abc@gmail.com";
        System.out.println("I am default constructor" + id + mobile + name + email);
    }

    public Customer(int id, int mobile, String name, String email) {
        this.id = id;
        this.mobile = mobile;
        this.name = name;
        this.email = email;
        System.out.println("I am all parameterized constructor" + id + mobile + name + email);
    }

    public Customer(int id, int mobile, String name) {
        this.id = id;
        this.mobile = mobile;
        this.name = name;
        System.out.println("I am three parameterized constructor" + id + mobile + name);
    }
}
