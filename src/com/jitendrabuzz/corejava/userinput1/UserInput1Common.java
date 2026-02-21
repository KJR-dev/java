package com.jitendrabuzz.corejava.userinput1;

public class UserInput1Common {
    public void userInput1Driver(String[] args) {
        PrintNaturalNumber naturalNumber = new PrintNaturalNumber();
        naturalNumber.printNumber(args);

        PrintReverseNaturalNumber reverseOrder = new PrintReverseNaturalNumber();
        reverseOrder.printReverseNaturalNumber(args);

        PrintNthOddNumber printNthOddNumber = new PrintNthOddNumber();
        printNthOddNumber.printNthOddNumber(args);

        PrintNthReverseOddNumber printReverseOddNumber = new PrintNthReverseOddNumber();
        printReverseOddNumber.printNthReverseOddNumber(args);

        PrintNthEvenNumber printEvenNumber = new PrintNthEvenNumber();
        printEvenNumber.printNthEvenNumber(args);

        PrintNthReverseEvenNumber printReverseEvenNumber = new PrintNthReverseEvenNumber();
        printReverseEvenNumber.printNthReverseEvenNumber(args);

        PrintNthSquaresNaturalNumber printNthSquaresNaturalNumber = new PrintNthSquaresNaturalNumber();
        printNthSquaresNaturalNumber.printNthSquaresNaturalNumber(args);

        PrintNthCubesNaturalNumber printNthCubesNaturalNumber = new PrintNthCubesNaturalNumber();
        printNthCubesNaturalNumber.printNthCubesNaturalNumber(args);

        PrintTable printTable = new PrintTable();
        printTable.printTable(args);
    }
}
