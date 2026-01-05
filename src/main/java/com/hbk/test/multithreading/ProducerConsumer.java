package com.hbk.test.multithreading;

import java.util.LinkedList;
import java.util.Queue;

public class ProducerConsumer {

    static Queue<String> queue = new LinkedList<>();
    private int capacity;

    ProducerConsumer(int capacity) {
        this.capacity = capacity;
    }

    public static void main(String[] args) {
        ProducerConsumer producerConsumer = new ProducerConsumer(5);
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 15; i++) {
                try {
                    producerConsumer.produce(String.valueOf(i));
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 15; i++) {
                try {
                    producerConsumer.consume();
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread.start();
        thread2.start();
    }

    public void produce(String s) throws InterruptedException {
        synchronized (queue) {
            if (queue.size() == capacity) {
                queue.wait();
            }
            queue.add(s);
            System.out.println("produced " + s);
            queue.notify();
        }

    }

    public void consume() throws InterruptedException {
        synchronized (queue) {
            if (queue.size() == 0) {
                queue.wait();
            }
            while (queue.size() != 0) {
                String s = queue.poll();
                System.out.println("Consumed " + s);
            }
            queue.notify();
        }

    }
}
