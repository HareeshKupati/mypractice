package com.hbk.test.multithreading;

import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumerBlockingQue {

    static BlockingQueue<String> queue = new ArrayBlockingQueue<>(5);

    public static void main(String[] args) {
        Thread thread = new Thread(() -> {
            for (int i = 0; i < 15; i++) {
                try {
//                    producerConsumer.produce(String.valueOf(i));
                    queue.put(String.valueOf(i));
                    System.out.println("produced " + i);
                    Thread.sleep(1000);

                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 15; i++) {
                try {
//                    producerConsumer.consume();
                    System.out.println("Consumed " +  queue.take());
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        thread.start();
        thread2.start();
    }


}
