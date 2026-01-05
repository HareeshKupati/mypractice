package com.hbk.test.java8;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test2 {
    public static void main(String[] args) {
        List list = List.of(12, 11, 10, 1, 1, 2, 2, 3, 3, 4, 5, 6, 7, 8, 9);
        System.out.println(list);
        System.out.println(list.stream().distinct()
                .map(String::valueOf)
                .collect(Collectors.joining(", ", "{", "}")));

        System.out.println(list.stream()
                .collect(Collectors.toMap(Function.identity(), e -> 1, (o, n) -> o + n)));

        System.out.println(list.stream()
                .collect(Collectors.toMap(Function.identity(), e -> 1, (o, n) -> o + n, LinkedHashMap::new)));

    }
}
