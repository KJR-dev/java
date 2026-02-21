package com.jitendrabuzz.javaframework.hashMap;

import java.util.Scanner;

public class CommonHashMap {
    Scanner sc = new Scanner(System.in);

    public void commonHashMapDriver() {
//        Student student = new Student();
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Enter student name");
//            String name = sc.nextLine();
//            System.out.println("Enter student mark");
//            Integer mark = sc.nextInt();
//            sc.nextLine();
//            student.addStudents(name, mark);
//        }
//        System.out.println("All students are");
//        student.displayStudents();
//        System.out.println("Enter student name for get mark");
//        String name = sc.nextLine();
//        student.displayParticularStudentMark(name);
//
//        CountCharacter countCharacter = new CountCharacter();
//        name = sc.nextLine();
//        System.out.println("enter name ");
//        countCharacter.setWord(name);
//        System.out.println("Name is " + countCharacter.getWord());
//        countCharacter.countCharacterOfWord();
//        System.out.print("Name is :- ");
//        countCharacter.viewCountCharacterOfWord();

//        Employee employee = new Employee();
//        for (int i = 0; i < 5; i++) {
//            System.out.println("Enter employee id");
//            Integer empId = sc.nextInt();
//            System.out.println("Enter employee name");
//            String name = sc.nextLine();
//            employee.setEmp(empId, name);
//            sc.next();
//        }
//        System.out.println("Enter emp id to check exist or not ");
//        Integer empId = sc.nextInt();
//        employee.checkEmpExist(empId);

        Duplicate duplicate = new Duplicate();
        duplicate.removeDuplicate();

        NonRepeated nonRepeated = new NonRepeated();
        nonRepeated.nonRepeated();


    }
}
