package com.hbk.test.observer;

public class AndroidAppObserver implements  Observer {

    @Override
    public void callback(Observable observable) {
        System.out.println("AndroidAppObserver is notified. New stock is "+observable.getStock());
    }
}
