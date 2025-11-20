package com.web.dev.xmlconfig;

public class Shop {
    private final String name;
    private final Cashier cashier;
    private String address;

    public Shop(String name, Cashier cashier) {
        this.name = name;
        this.cashier = cashier;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void open() {
        System.out.println("Магазин \"" + name + "\" відкритий за адрессою: " + address);
        System.out.println("На кассі працює: " + cashier);
        cashier.sell("Ноутбук за 1200$");
    }
}