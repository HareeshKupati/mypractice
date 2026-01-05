package com.hbk.test.singleton;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Client1 {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(Singleton1::getInstance);
        CompletableFuture<Void> completableFuture2 = CompletableFuture.runAsync(Singleton1::getInstance);
        completableFuture.join();
        completableFuture2.join();
    }
}
