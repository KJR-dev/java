package com.jitendrabuzz.corejava.classandobject;

public class Course {
    private String courseld, courseName;
    private int duration, fee;

    public String getCourseld() {
        return courseld;
    }

    public void setCourseld(String courseld) {
        this.courseld = courseld;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public int getFee() {
        return fee;
    }

    public void setFee(int fee) {
        this.fee = fee;
    }
}
