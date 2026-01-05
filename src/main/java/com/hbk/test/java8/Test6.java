package com.hbk.test.java8;

import java.util.Comparator;
import java.util.LinkedList;
import java.util.stream.Collectors;

public class Test6 {
    public static void main(String[] args) {
        Test4.employees.stream().collect(Collectors.toCollection(LinkedList::new)).forEach(System.out::println);
        System.out.println("---------------------------------------------");
        Test4.employees.stream().max(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);
        System.out.println("---------------------------------------------");
        System.out.println(Test4.employees.stream().skip(1).limit(2).collect(Collectors.toList()));
        System.out.println("---------------------------------------------");
        Test4.employees.stream().min(Comparator.comparing(Employee::getSalary)).ifPresent(System.out::println);
        System.out.println("---------------------------------------------");
        Test4.employees.stream().findFirst().ifPresent(System.out::println);
        System.out.println("---------------------------------------------");
        Test4.employees.stream().findAny().ifPresent(System.out::println);
    }
}
