package com.jitendrabuzz.corejava.staticquestion;

public class SuperCar {
    private String ownerName, colour, brand;
    private int price;

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    private static SuperCar ref;

    public static SuperCar getInstance() {
        if (ref == null) {
            ref = new SuperCar();
            return ref;
        }
        return null;
    }
}
