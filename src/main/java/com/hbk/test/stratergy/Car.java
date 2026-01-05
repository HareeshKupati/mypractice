package com.hbk.test.stratergy;

public class Car implements Vehicle{
    EngineStratargy engineStratargy;

    public Car(EngineStratargy engineStratargy) {
        this.engineStratargy = engineStratargy;
    }

    @Override
    public void getEngine() {
        System.out.println("I am Car and " + engineStratargy.getEngine());
    }
}
