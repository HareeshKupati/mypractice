package com.hbk.test.multithreading;

public class TestVolatile {

    private static boolean exit = false;

    public static void main(String[] args) {
        System.out.println("Started Main Thread");
        Runnable runnable = ()-> {

            while (!exit){
                System.out.println("in side Thread " + Thread.currentThread().getName());
                try {
                    Thread.sleep(0,100);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }

        };
        Thread thread = new Thread(runnable);
        thread.start();
        Thread thread2 = new Thread(runnable);
        thread2.start();
        try {
            Thread.sleep(0,100);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        exit = true;
        System.out.println("Finished Main Thread");
    }
}
