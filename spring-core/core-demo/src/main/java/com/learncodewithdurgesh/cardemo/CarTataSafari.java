package com.learncodewithdurgesh.cardemo;

public class CarTataSafari {
    //define the engine for car this object initialization
    private Engine engine;

    //setter injection
    public void setEngine(Engine engine) {
        System.out.println("setting engine....");
        this.engine = engine;
    }


    public void startCar() throws InterruptedException {
        System.out.println("Tata Safari is starting ....");
        this.engine.start();
        System.out.println("Safari started...");
        System.out.println("---------------------");
    }
}
