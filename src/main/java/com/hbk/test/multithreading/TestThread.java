package com.hbk.test.multithreading;

public class TestThread {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Started thread "+ Thread.currentThread().getName());
        Thread thread = new Thread(()-> {
            System.out.println("Started thread "+ Thread.currentThread().getName());

            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Ended thread "+ Thread.currentThread().getName());
        });
        thread.start();
        thread.join();
        System.out.println("Ended thread "+ Thread.currentThread().getName());
    }
}
