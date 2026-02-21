package com.jitendrabuzz.corejava.packageandimport;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PrintDate {
    public static void printDate() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("today date :- " + f.format(now));
    }
}
