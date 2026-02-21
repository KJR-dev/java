package com.jitendrabuzz.corejava.inheritance;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CommonInheritance {
    public void commonInheritanceDriver() {
//        Employee employee = new Employee();
//        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter name ");
//        String name = sc.nextLine();
//        System.out.println("Enter age ");
//        int age = sc.nextInt();
//        System.out.println("Enter salary ");
//        double salary = sc.nextDouble();
//
//        employee.input(name, age, salary);
//        employee.display();
//
//        Customer customer = new Customer("Jitu", 101, 5000);
//        customer.checkBalance();
//        customer.deposit(1000);
//        customer.checkBalance();
//        customer.withdraw(2000);
//        customer.checkBalance();

        ThickCircle thickCircle = new ThickCircle();
        thickCircle.setRadious(5);
        thickCircle.setThickness(2);
        System.out.println("Hollow area: " + thickCircle.getHollowArea());
        System.out.println("Thickness area: " + thickCircle.getThicknessArea());

        DetailedContact detailedContact = new DetailedContact();
        detailedContact.setContactName("Jitu");
        detailedContact.setMobileNo(78787878);
        detailedContact.setEmail("gfhdshahg.conv");

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate date = LocalDate.parse("06/03/1996", formatter);
        LocalDateTime dob = date.atStartOfDay();
        detailedContact.setDob(dob);

        System.out.println(detailedContact.getContactName());
        System.out.println(detailedContact.getMobileNo());
        System.out.println(detailedContact.getDob());
        System.out.println(detailedContact.getEmail());


    }
}
