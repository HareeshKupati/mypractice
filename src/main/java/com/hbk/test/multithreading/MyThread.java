package com.hbk.test.multithreading;

public class MyThread extends Thread {

    static boolean exit = false;

    @Override
    public void run() {
        while (!exit) {
            System.out.println("In thread " + Thread.currentThread().getName());
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    public void exit() {
        exit = true;
    }
}
