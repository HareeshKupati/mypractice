package com.hbk.test.multithreading;

public class WaitNotifyTest {

    static int count = 0;

    public static void main(String[] args) {
        Thread thread1 = new Thread(
                () -> {
                    synchronized (System.out) {
                        while (count < 10) {

                            if (count % 2 == 1) {
                                try {
                                    System.out.notify();
                                    System.out.wait();
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            System.out.println("Thread is " + Thread.currentThread().getName() + " and count " + count);
                            count++;
                        }

                        System.out.notifyAll();
                    }
                }
        );
        Thread thread2 = new Thread(
                () -> {
                    synchronized (System.out) {
                        while (count < 10) {

                            if (count % 2 == 0) {
                                try {
                                    System.out.notify();
                                    System.out.wait();
                                } catch (InterruptedException e) {
                                    throw new RuntimeException(e);
                                }
                            }
                            System.out.println("Thread is " + Thread.currentThread().getName() + " and count " + count);
                            count++;
                        }
                        System.out.notifyAll();
                    }
                }
        );
        thread2.start();
        thread1.start();
    }
}
