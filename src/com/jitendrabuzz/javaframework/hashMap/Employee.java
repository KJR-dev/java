package com.jitendrabuzz.javaframework.hashMap;

import java.util.HashMap;

public class Employee {
    private int empId;
    private String name;
    HashMap<Integer, String> hash = new HashMap<>();

    public void setEmp(Integer empId, String name) {
        hash.put(empId, name);
    }

    public void checkEmpExist(Integer empId) {
        if (hash.containsKey(empId)) {
            System.out.println(empId + " is exist");
            System.out.println("Employee Name: " + hash.get(empId));
        } else {
            System.out.println("Employee not found");
        }
    }
}
