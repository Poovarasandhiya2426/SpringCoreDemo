package com.nimblix;

public class Car {

    private Engine engine;

    public Car() {
        System.out.println("Car Bean Created");
    }

    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    public void drive() {
        engine.start();
        System.out.println("Car is Moving...");
    }
}
