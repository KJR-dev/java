package com.jitendrabuzz.corejava.wrapperclasse;

public class IsPassOrFail {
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

    public Boolean isPassOrNot() {
        final Integer passMark = 30;
        Integer sum = physics + chemistry + mathematics + english + hindi;
        if (sum > passMark)
            return true;
        return false;
    }
}
