package com.hbk.test.executerservice;

import java.util.concurrent.*;

public class Test {

    private String getFirstName() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Hareesh";
    }

    private String getLastName()  {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        return "Kupate";
    }

    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Long startTime = System.currentTimeMillis();
        System.out.println("Thread started " + Thread.currentThread().getName());
        Test test = new Test();
        ExecutorService executorService = Executors.newFixedThreadPool(2);
        Future lastNameFuture = executorService.submit(test::getLastName);
        System.out.println(test.getFirstName() +" "+ lastNameFuture.get());
        executorService.shutdown();
        System.out.println("Thread ended " + Thread.currentThread().getName() +" and time taken "+ (System.currentTimeMillis() - startTime));
        startTime = System.currentTimeMillis();
        CompletableFuture completableFuture = CompletableFuture
                .supplyAsync(test::getFirstName);
        String lastName = test.getLastName();
        completableFuture.whenComplete((rs, ex)-> System.out.println(rs +" "+lastName));
        System.out.println("Thread ended " + Thread.currentThread().getName() +" and time taken "+ (System.currentTimeMillis() - startTime));
    }
}
