package com.hbk.test.singleton;

public class Singleton1 {
    private Singleton1() {
        System.out.println("Instance created!!");
    }

    public static Singleton1 getInstance() {
        return InstanceProvider.instance;
    }

    private static class InstanceProvider {
        private static Singleton1 instance = new Singleton1();
    }
}
