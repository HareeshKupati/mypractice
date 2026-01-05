package com.hbk.test.observer;

public class Client {
    public static void main(String[] args) {
        Observable itemObserver = new Item();
        itemObserver.add(new WebAppObserver());
        itemObserver.add(new AndroidAppObserver());
        itemObserver.addStock(10);
        itemObserver.addStock(-10);
        itemObserver.addStock(1);
    }
}
