package com.hbk.test.stratergy;

public class Jeep implements Vehicle {

    EngineStratargy engineStratargy;

    public Jeep(EngineStratargy engineStratargy) {
        this.engineStratargy = engineStratargy;
    }

    @Override
    public void getEngine() {
        System.out.println("I am Jeep and " + engineStratargy.getEngine());
    }
}
