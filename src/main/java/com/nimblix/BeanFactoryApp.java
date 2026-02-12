package com.nimblix;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class BeanFactoryApp {

    public static void main(String[] args) {

        System.out.println("Before getBean()");

        BeanFactory factory =
                new XmlBeanFactory(new ClassPathResource("beans.xml"));

        System.out.println("After Container Created");

        Car car = (Car) factory.getBean("car");

        car.drive();
    }
}
