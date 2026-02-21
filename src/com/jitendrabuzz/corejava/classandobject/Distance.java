package com.jitendrabuzz.corejava.classandobject;

public class Distance {
    private int km, m, cm;

    public void setDistance(int km, int m, int cm) {
        this.km = km;
        this.m = m;
        this.cm = cm;
    }

    public void displayDistance() {
        System.out.println(km + " km " + m + " m " + cm + " cm");
    }

    Distance addDistance(Distance object) {
        Distance result = new Distance();

        result.km = this.km + object.km;
        result.m = this.m + object.m;
        result.cm = this.cm + object.cm;

        if (result.cm > 100) {
            result.m += result.cm / 100;
            result.cm = result.cm % 100;
        }
        if (result.m >= 1000) {
            result.km += result.m / 1000;
            result.m = result.m % 1000;
        }
        return result;
    }
}
