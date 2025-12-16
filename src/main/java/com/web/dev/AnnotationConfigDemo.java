package com.web.dev;

import com.web.dev.config.AppConfig;
import com.web.dev.xmlconfig.Shop;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AnnotationConfigDemo {
    public static void main(String[] args) {
        System.setProperty("file.encoding", "UTF-8");

        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            Shop shop = context.getBean(Shop.class);
        }
    }
}