package com.jitendrabuzz.corejava.classandobject;

public class CO {
    public void driver() {
        com.jitendrabuzz.corejava.classandobject.Complex complex = new Complex();
        complex.setValue(2, 3);
        complex.printValue();

        Complex c = new Complex();
        c.setValue(3, 5);
        c.printValue();

        RepresentTime t = new RepresentTime();
        t.setTime(3, 45, 20);
        t.showTime();

        Cuboid cuboid = new Cuboid();
        cuboid.setLength(2);
        cuboid.setBreadth(2);
        cuboid.setHeight(2);
        System.out.println("Length is " + cuboid.getLength());
        System.out.println("Breadth is " + cuboid.getBreadth());
        System.out.println("Height is " + cuboid.getHeight());
        System.out.println("Volume is " + cuboid.getVolume());
        System.out.println("Surface area is " + cuboid.getSurfaceArea());

        Employee employee = new Employee();
        employee.setEmpld(101);
        employee.setName("Jitendra Sahoo");
        employee.setSalary(600000);
        System.out.println("Employee id is " + employee.getEmpld());
        System.out.println("Employee name is " + employee.getName());
        System.out.println("Employee salary is " + employee.getSalary());

        Contact contact = new Contact();
        contact.setId("1001");
        contact.setFirstName("Jitendra");
        contact.setLastName("Sahoo");
        contact.setMobileNo("7978020151");
        contact.setEmailId("Sahooj123@gmail.com");
        System.out.println("Contact id is " + contact.getId());
        System.out.println("Contact first name is " + contact.getFirstName());
        System.out.println("Contact last name is " + contact.getLastName());
        System.out.println("Contact mobile number is " + contact.getMobileNo());
        System.out.println("Contact email id is " + contact.getEmailId());

        Question question = new Question();
        question.setQueNo("1");
        question.setQue("What is your name?");
        question.setOptionA("jit");
        question.setOptionB("jitendra");
        question.setOptionC("Jitu");
        question.setOptionD("Jitendra Sahoo");
        question.setAnswer("Jitendra Sahoo");
        System.out.println("Question id is " + question.getQueNo());
        System.out.println("Question is " + question.getQue());
        System.out.println("Question is option A is " + question.getOptionA());
        System.out.println("Question is option B is " + question.getOptionB());
        System.out.println("Question is option C is " + question.getOptionC());
        System.out.println("Question is option D is " + question.getOptionD());
        System.out.println("Answer is " + question.getAnswer());

        Course course = new Course();
        course.setCourseld("1001");
        course.setCourseName("Java");
        course.setDuration(45);
        course.setFee(5000);
        System.out.println("Course id is " + course.getCourseld());
        System.out.println("Course name is " + course.getCourseName());
        System.out.println("Course duration is " + course.getDuration());
        System.out.println("Course fee is " + course.getFee());

        Distance distance1 = new Distance();
        Distance distance2 = new Distance();
        distance1.setDistance(2, 500, 80);
        distance2.setDistance(1, 750, 50);
        Distance result = distance1.addDistance(distance2);
        System.out.print("First Distance: ");
        distance1.displayDistance();
        System.out.print("Second Distance: ");
        distance2.displayDistance();
        System.out.print("Total Distance: ");
        result.displayDistance();

        Circle circle = new Circle();
        circle.setRadius(7);
        System.out.println("Radius of circle is " + circle.getRadius());
        System.out.println("Area of circle is " + circle.calculateArea());
        System.out.println("Circumference of Circle is " + circle.calculateCircumference());

        Book book = new Book();
        book.setBookId("100");
        book.setTitle("Java");
        book.setAuthor("I am");
        book.setPrice(2000);
        System.out.println("Book Id is " + book.getBookId());
        System.out.println("Book title is " + book.getTitle());
        System.out.println("Book author is " + book.getAuthor());
        System.out.println("Book price is " + book.getPrice());


    }

}

