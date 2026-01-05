package com.hbk.test.java8;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test1 {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Hareesh", "Krishna", "Soumya", "Hareesh", null, "", " ", "\n");

        Stream<String> namesStream = names.stream();
        System.out.println(namesStream.filter(Objects::nonNull)
                .collect(Collectors.joining(
                        ","
                )));

        System.out.println(names.stream().filter(Objects::nonNull)
                .collect(Collectors.groupingBy(e -> e, Collectors.joining(",", "|", "|"))));

        System.out.println(names.stream().filter(Objects::nonNull)
                .collect(Collectors.toMap(e -> e, e -> 1, (o, n) -> o + n)));

    }
}
