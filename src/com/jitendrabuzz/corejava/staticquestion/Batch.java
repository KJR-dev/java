package com.jitendrabuzz.corejava.staticquestion;

import java.util.Date;

public class Batch {
    private static int batchCode, noOfBatches;
    private int noOfStudent, time, days;
    private String courseName;
    private static Date startDate;

    public Batch() {
        ++batchCode;
        ++noOfBatches;
        startDate = new Date();
    }

    public void setNoOfStudent(int noOfStudent) {
        this.noOfStudent = noOfStudent;
    }

    public void setTime(int time) {
        this.time = time;
    }

    public void setDays(int days) {
        this.days = days;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public static int getBatchCode() {
        return batchCode;
    }

    public static int getNoOfBatches() {
        return noOfBatches;
    }

    public static Date getStartDate() {
        return startDate;
    }

    public int getNoOfStudent() {
        return noOfStudent;
    }

    public int getTime() {
        return time;
    }

    public int getDays() {
        return days;
    }

    public String getCourseName() {
        return courseName;
    }
}
