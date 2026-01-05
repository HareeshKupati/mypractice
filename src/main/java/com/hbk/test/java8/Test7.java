package com.hbk.test.java8;

import java.util.Arrays;
import java.util.stream.IntStream;

public class Test7 {
    public static void main(String[] args) {
        Long startTime = System.currentTimeMillis();
        IntStream.range(0, 1000000000).parallel().reduce(0, (a, b) -> a+b);
        System.out.println(System.currentTimeMillis()-startTime);
        startTime = System.currentTimeMillis();
        IntStream.range(0, 1000000000).reduce(0, (a, b) -> a+b);
        System.out.println(System.currentTimeMillis()-startTime);
    }
}
