package com.web.dev;

import com.web.dev.xmlconfig.Shop;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class XmlConfigDemo {
    public static void main(String[] args) {
        var context = new ClassPathXmlApplicationContext("spring-xml-config.xml");
        Shop shop = context.getBean("shop", Shop.class);
        context.close();
    }
}