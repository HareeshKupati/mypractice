package com.hbk.test.observer;

public class WebAppObserver  implements  Observer {

    @Override
    public void callback(Observable observable) {
        System.out.println("WebAppObserver is notified. New stock is "+observable.getStock());
    }
}
