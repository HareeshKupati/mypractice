package com.hbk.test.observer;

public interface Observable {
    void add(Observer observer);

    void remove(Observer observer);

    void notifyObservers();

    int getStock();

    void addStock(int stock);

}
