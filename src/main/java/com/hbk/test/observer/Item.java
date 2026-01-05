package com.hbk.test.observer;

import java.util.ArrayList;
import java.util.List;

public class Item implements Observable {

    private int stock;

    @Override
    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public void addStock(int stock) {
        setStock(this.stock + stock);
        if(getStock() > 0) {
            notifyObservers();
        }
    }

    private static final List<Observer> OBSERVERS = new ArrayList<>();
    @Override
    public void add(Observer observer) {
        OBSERVERS.add(observer);
    }

    @Override
    public void remove(Observer observer) {
        OBSERVERS.remove(observer);
    }

    @Override
    public void notifyObservers() {
        OBSERVERS.stream().forEach(e-> e.callback(this));
    }
}
