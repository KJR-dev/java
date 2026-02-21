package com.jitendrabuzz.javaframework.hashMap;

import java.util.HashMap;

public class Student {
    HashMap<String, Integer> student = new HashMap<>();


    public void addStudents(String studentName, Integer mark) {
        student.put(studentName, mark);
    }

    public void displayStudents() {
        System.out.println(student);
    }

    public void displayParticularStudentMark(String studentName) {
        System.out.println("The mark of " + studentName + " is " + student.get(studentName));
    }

}
