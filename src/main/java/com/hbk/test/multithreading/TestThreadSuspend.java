package com.hbk.test.multithreading;

public class TestThreadSuspend {
    public static void main(String[] args) {
        System.out.println("started thread " + Thread.currentThread().getName());
        Thread thread = new Thread(() -> {
            while (true)
                System.out.println("executing thread " + Thread.currentThread().getName());
        });
        thread.start();
        try {
            Thread.sleep(0, 1);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
//        thread.suspend();
//        thread.resume();
        thread.stop();
        System.out.println("finished thread " + Thread.currentThread().getName());
    }
}
