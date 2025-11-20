package com.web.dev.xmlconfig;

public class Cashier {
    private final Printer printer;
    private String name;
    private int shift;

    public Cashier(Printer printer) {
        this.printer = printer;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setShift(int shift) {
        this.shift = shift;
    }

    public void sell(String product) {
        System.out.println("Кассир " + name + " (зміна " + shift + ") продає: " + product);
        printer.print("Чек: " + product + " — оплачено.");
    }
}