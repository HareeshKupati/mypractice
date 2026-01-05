package com.hbk.test.java8;

import java.util.Comparator;
import java.util.stream.Collectors;

public class Test8 {

    public static void main(String[] args) {
        Test4.employees.stream().forEach(System.out::println);
        System.out.println(Test4.employees.stream().collect(Collectors.counting()));
        System.out.println(Test4.employees.stream().collect(Collectors.summingInt(Employee::getSalary)));
        System.out.println(Test4.employees.stream().collect(Collectors.minBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(Test4.employees.stream().collect(Collectors.averagingInt(Employee::getSalary)));
        System.out.println(Test4.employees.stream().collect(Collectors.maxBy(Comparator.comparing(Employee::getSalary))));
        System.out.println(Test4.employees.stream().collect(Collectors.summarizingInt(Employee::getSalary)));
    }
}
