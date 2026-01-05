package com.hbk.test.multithreading;

public class Test {

    public static void main(String[] args) {
        System.out.println("Main Thread Started");
        MyThread thread = new MyThread();
        MyThread thread2 = new MyThread();
        thread.start();
        thread2.start();

        try {
            Thread.sleep(100,1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        thread.exit();
        System.out.println("Main Thread ended");
    }
}
