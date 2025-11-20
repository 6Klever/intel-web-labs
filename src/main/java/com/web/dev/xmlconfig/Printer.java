package com.web.dev.xmlconfig;

public class Printer {
    private final String model;
    private int inkLevel;

    public Printer(String model) {
        this.model = model;
    }

    public void setInkLevel(int inkLevel) {
        this.inkLevel = inkLevel;
    }

    public void print(String text) {
        if (inkLevel > 0) {
            System.out.println("[Printer " + model + "] Друк: " + text);
            inkLevel -= 10;
        } else {
            System.out.println("[Printer " + model + "] Чорнила закінчились !");
        }
    }

    public String getModel() {
        return model;
    }
}