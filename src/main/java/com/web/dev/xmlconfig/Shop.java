package com.web.dev.xmlconfig;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Shop {
    private final String name;
    private final Cashier cashier;
    private String address;

    public Shop(@Value("${shop.name}") String name, Cashier cashier) {
        this.name = name;
        this.cashier = cashier;
    }

    @Autowired
    @Value("${shop.address}")
    public void setAddress(String address) {
        this.address = address;
    }

    @PostConstruct
    public void open() {
        System.out.println("\n=== Магазин \"" + name + "\" відкрито ===");
        System.out.println("Адресса: " + address);
        System.out.println("На кассі: " + cashier);
        System.out.println("→ Продажа тестового товара...");
        cashier.sell("Ноутбук за 1200$");
        cashier.sell("Мишка за 25$");
    }

    @PreDestroy
    public void close() {
        System.out.println("=== Магазин \"" + name + "\" Закривається. ===\n");
    }
}