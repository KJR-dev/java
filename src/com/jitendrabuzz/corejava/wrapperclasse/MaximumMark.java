package com.jitendrabuzz.corejava.wrapperclasse;

public class MaximumMark {
    private Integer physics, mathematics, chemistry, english, hindi;

    public Integer getPhysics() {
        return physics;
    }

    public void setPhysics(Integer physics) {
        this.physics = physics;
    }

    public Integer getMathematics() {
        return mathematics;
    }

    public void setMathematics(Integer mathematics) {
        this.mathematics = mathematics;
    }

    public Integer getChemistry() {
        return chemistry;
    }

    public void setChemistry(Integer chemistry) {
        this.chemistry = chemistry;
    }

    public Integer getEnglish() {
        return english;
    }

    public void setEnglish(Integer english) {
        this.english = english;
    }

    public Integer getHindi() {
        return hindi;
    }

    public void setHindi(Integer hindi) {
        this.hindi = hindi;
    }

    public Integer getMaximumMark() {
        Integer max = physics;
        if (max < mathematics)
            max = mathematics;

        if (max < chemistry)
            max = chemistry;

        if (max < english)
            max = english;

        if (max < hindi)
            max = hindi;
        return max;
    }
}
