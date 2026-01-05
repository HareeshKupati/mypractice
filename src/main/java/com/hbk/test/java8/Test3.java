package com.hbk.test.java8;

import java.util.List;
import java.util.stream.Collectors;

public class Test3 {
    public static void main(String[] args) {
        List<Integer> integers = List.of(10, 9, 3, 5, 6, 4, 7, 8, 1, 2);
        System.out.println(integers);
        System.out.println(integers.stream().map(String::valueOf)
                .collect(Collectors.joining(", ", "{", "}")));
        integers.stream().findFirst().ifPresent(System.out::println);
        System.out.println(integers.stream().skip(2)
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]")));
        System.out.println(integers.stream().skip(1).limit(integers.size()-2)
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "[", "]")));
        System.out.println("count : "+integers.stream().count());
        System.out.println("max : "+integers.stream().max(Integer::compareTo).get());
        System.out.println("min : "+integers.stream().min(Integer::compareTo).get());
    }
}
