package com.jitendrabuzz.corejava.constructor;

public class CommonConstructor {
    public void commonConstructorDriver() {
        Person person1 = new Person();
        Person person2 = new Person("Jitendra");
        Person person3 = new Person(32);
        Person person = new Person("Jitendra", 32);

        Employee employee1 = new Employee();
        Employee employee2 = new Employee("Jitendra", 32000.0);

        Box box1 = new Box();
        Box box2 = new Box(1);
        Box box3 = new Box(1, 2, 3);

        Time time1 = new Time();
        Time time2 = new Time(1);
        Time time3 = new Time(1, 2, 3);

        Customer customer1 = new Customer();
        Customer customer2 = new Customer(102, 799788879, "Jitu", "gamil.com");
        Customer customer3 = new Customer(102, 799788879, "Jitu");
    }
}
