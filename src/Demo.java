package com.hbk.demo;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Demo {
    public static void main(String[] args) {

        // filter string begining with a ["apple". "pineapple"]
        String[] str = {"apple","apple","pineapple"};
        System.out.println(Stream.of(str).filter(e-> e.startsWith("a")).collect(Collectors.toList()));
        System.out.println(Stream.of(str).collect(Collectors.groupingBy(Function.identity(), Collectors.counting())));
        int[] ir = {3,2};
        System.out.println(IntStream.of(ir).mapToObj(Integer::valueOf).collect(Collectors.toList()));

        Set<Employee> employees = new TreeSet<>();
        employees.add(new Employee("Hareesh"));


    }
}

class Employee {
    String name;
    Employee(String name){
        this.name = name;
    }
}
