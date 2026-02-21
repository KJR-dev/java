package com.jitendrabuzz.corejava.packageandimport;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class PrintTime {
    public static void printTime() {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter f = DateTimeFormatter.ofPattern("hh:mm:ss");
        System.out.println("today date :- " + f.format(now));
    }
}
