package com.hbk.test.java8;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Test9 {
    public static void main(String[] args) {
        Comparator<Map.Entry<String, List<Integer>>> cmp = Map.Entry.comparingByValue(Comparator.comparingInt(o -> ((List) o).size()));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment)));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList())));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.groupingBy(Employee::getGender))));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.groupingBy(Employee::getGender, Collectors.counting()))));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.filtering(e-> e.getGender().equals("Male"), Collectors.toList()))));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary)))));
        System.out.println(Test4.employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.minBy(Comparator.comparing(Employee::getSalary)))));

    }
}
