package com.hbk.test.singleton;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class Client {
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        CompletableFuture<Void> completableFuture = CompletableFuture.runAsync(Singleton::getInstance);
        CompletableFuture<Void> completableFuture2 = CompletableFuture.runAsync(Singleton::getInstance);
        completableFuture.join();
        completableFuture2.join();
    }
}
