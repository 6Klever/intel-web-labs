package com.web.dev.xmlconfig;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Cashier {
    private final Printer printer;
    private String name;
    private int shift;

    @Autowired
    public Cashier(Printer printer) {
        this.printer = printer;
    }

    @Value("${cashier.name}")
    public void setName(String name) {  // DI через setter
        this.name = name;
    }

    @Value("${cashier.shift}")
    public void setShift(int shift) {
        this.shift = shift;
    }

    @PostConstruct
    public void startShift() {
        System.out.println("Касир " + name + " починає зміну №" + shift);
    }

    @PreDestroy
    public void endShift() {
        System.out.println("Касир " + name + " зікінчує зміну");
    }

    public void sell(String product) {
        System.out.println("Касир " + name + " продає: " + product);
        printer.print("Чек: " + product + " — оплачено!");
    }

    @Override
    public String toString() {
        return name + " (зміна " + shift + ")";
    }
}