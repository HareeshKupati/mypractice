package com.hbk.test.stratergy;

public class Client {
    public static void main(String[] args) {
        Vehicle vehicle = new Car(new AMTEngineStratergy());
        vehicle.getEngine();

        vehicle = new Jeep(new AMTEngineStratergy());
        vehicle.getEngine();

        vehicle = new SportsCar(new TurboEngineStratergy());
        vehicle.getEngine();

    }
}
