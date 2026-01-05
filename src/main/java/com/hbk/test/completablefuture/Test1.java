package com.hbk.test.completablefuture;

import java.util.concurrent.*;

public class Test1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException, TimeoutException {
        Executor executor = Executors.newFixedThreadPool(3);
        System.out.println("Thread started " + Thread.currentThread().getName());
        CompletableFuture.runAsync(() -> {
            System.out.println("Thread started " + Thread.currentThread().getName());
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Thread completed " + Thread.currentThread().getName());
        }, executor).thenRunAsync(() -> {
            System.out.println("Thread executing " + Thread.currentThread().getName());
        }, executor).whenCompleteAsync((v, ex) -> {
            System.out.println("Thread executing " + Thread.currentThread().getName());
        }, executor).thenApplyAsync(e -> {
            System.out.println("Thread executing " + Thread.currentThread().getName());
            System.out.println("e " + e);
            return e;
        }).join();


        System.out.println("Thread completed " + Thread.currentThread().getName());
    }
}
