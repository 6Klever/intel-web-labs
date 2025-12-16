package com.web.dev.xmlconfig;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Printer {
    private final String model;
    private int inkLevel;

    public Printer(@Value("${printer.model}") String model) {
        this.model = model;
    }

    @Value("${printer.ink}")
    public void setInkLevel(int inkLevel) {
        this.inkLevel = inkLevel;
    }

    @PostConstruct
    public void init() {
        System.out.println("[Принтер " + model + "] Запущаний. Чорнила: " + inkLevel + "%");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("[Принтер " + model + "] Виключається...");
    }

    public void print(String text) {
        if (inkLevel-- > 0) {
            System.out.println("[Принтер " + model + "] Друк: " + text);
        } else {
            System.out.println("[Принтер " + model + "] Чорнила закінчились!");
        }
    }

    public String getModel() { return model; }
}