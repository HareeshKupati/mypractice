package com.hbk.test.stratergy;

public class SportsCar implements Vehicle{
    EngineStratargy engineStratargy;

    public SportsCar(EngineStratargy engineStratargy) {
        this.engineStratargy = engineStratargy;
    }

    @Override
    public void getEngine() {
        System.out.println("I am SportsCar and " + engineStratargy.getEngine());
    }
}
