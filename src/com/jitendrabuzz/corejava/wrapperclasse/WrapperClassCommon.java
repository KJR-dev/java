package com.jitendrabuzz.corejava.wrapperclasse;

public class WrapperClassCommon {
    public void wrapperClassDrive(String[] args) {
        Circle circle = new Circle();
        circle.setRadius(12.0);
        System.out.println("Radius is " + circle.getRadius());
        System.out.println("Area is " + circle.getArea());
        System.out.println("Circumferene is " + circle.getCircumferene());

        MarkSheet markSheet = new MarkSheet();
        markSheet.setChemistry(10);
        markSheet.setEnglish(12);
        markSheet.setHindi(12);
        markSheet.setMathematics(11);
        markSheet.setPhysics(23);
        System.out.println("Chemistry is " + markSheet.getChemistry());
        System.out.println("English is " + markSheet.getEnglish());
        System.out.println("Hindi is " + markSheet.getChemistry());
        System.out.println("Mathematics is " + markSheet.getMathematics());
        System.out.println("Physics is " + markSheet.getPhysics());

        MaximumMark maxMark = new MaximumMark();
        maxMark.setChemistry(10);
        maxMark.setEnglish(12);
        maxMark.setHindi(12);
        maxMark.setMathematics(11);
        maxMark.setPhysics(23);
        System.out.println("Chemistry is " + maxMark.getChemistry());
        System.out.println("English is " + maxMark.getEnglish());
        System.out.println("Hindi is " + maxMark.getChemistry());
        System.out.println("Mathematics is " + maxMark.getMathematics());
        System.out.println("Physics is " + maxMark.getPhysics());
        System.out.println("Maximum mark is " + maxMark.getMaximumMark());

        AverageMark averageMark = new AverageMark();
        averageMark.setChemistry(10);
        averageMark.setEnglish(10);
        averageMark.setHindi(10);
        averageMark.setMathematics(10);
        averageMark.setPhysics(11);
        System.out.println("Chemistry is " + averageMark.getChemistry());
        System.out.println("English is " + averageMark.getEnglish());
        System.out.println("Hindi is " + averageMark.getChemistry());
        System.out.println("Mathematics is " + averageMark.getMathematics());
        System.out.println("Physics is " + averageMark.getPhysics());
        System.out.println("Maximum mark is " + averageMark.getAverageMark());

        IsPassOrFail isPassOrFail = new IsPassOrFail();
        isPassOrFail.setChemistry(10);
        isPassOrFail.setEnglish(10);
        isPassOrFail.setHindi(10);
        isPassOrFail.setMathematics(10);
        isPassOrFail.setPhysics(11);
        System.out.println("Chemistry is " + isPassOrFail.getChemistry());
        System.out.println("English is " + isPassOrFail.getEnglish());
        System.out.println("Hindi is " + isPassOrFail.getChemistry());
        System.out.println("Mathematics is " + isPassOrFail.getMathematics());
        System.out.println("Physics is " + isPassOrFail.getPhysics());
        System.out.println("Student is " + (isPassOrFail.isPassOrNot() ? "Pass" : "Fail"));

        CommandLineArguments commandLineArguments = new CommandLineArguments();
        commandLineArguments.addTwoNumbers(args);
        commandLineArguments.addNthNumbers(args);
        commandLineArguments.printString(args);
        commandLineArguments.lcm(args);
        commandLineArguments.isPrime(args);
        commandLineArguments.factorial(args);
        commandLineArguments.sumOfDigit(args);
        commandLineArguments.greatestNum(args);
        commandLineArguments.hcf(args);
    }
}
