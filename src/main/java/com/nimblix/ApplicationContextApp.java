package com.nimblix;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ApplicationContextApp {

    public static void main(String[] args) {

        System.out.println("Before Container Created");

        ApplicationContext context =
                new ClassPathXmlApplicationContext("beans.xml");

        System.out.println("After Container Created");

        Car car = context.getBean("car", Car.class);

        car.drive();
    }
}
