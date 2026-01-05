package com.hbk.test.java8;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class Test4 {

    static List<Employee> employees = List.of(Employee.of(1, "Hareesh", "DEV", 1000, "Male", Arrays.asList("User", "GlobalAdmin")),
            Employee.of(2, "Soumya", "DEV", 2000, "Female", Arrays.asList("User")),
            Employee.of(3, "Sai", "DEV", 3000, "Male", Arrays.asList("User", "Admin")),
            Employee.of(4, "Krishna", "DOC", 4000, "Male", Arrays.asList("User", "GlobalAdmin")),
            Employee.of(5, "Gubbu", "DOC", 5000,"Male", Arrays.asList("User", "Admin")),
            Employee.of(6, "Viksha", "DOC", 6000,"Female", Arrays.asList("User")));

    public static void main(String[] args) {
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment)));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.toList())));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.groupingBy(Employee::getDepartment))));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.maxBy(Comparator.comparing(Employee::getSalary)))));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingInt(Employee::getSalary))));
//        System.out.println(String.valueOf(employees.stream().collect(Collectors.groupingBy(Employee::getGender, TreeMap::new, Collectors.counting()))));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.mapping(Employee::getId, Collectors.toList()))));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,
//                Collectors.filtering(e-> e.getGender().equals("Male"), Collectors.mapping(Employee::getName,Collectors.toCollection(LinkedList::new))))));
//        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getDepartment, Collectors.summarizingInt(Employee::getSalary))));

        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender)));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.toList())));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.toCollection(LinkedHashSet::new))));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.groupingBy(Employee::getDepartment))));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.mapping(Employee::getName, Collectors.toList()))));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.counting())));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.maxBy(Comparator.comparing(Employee::getSalary)))));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.maxBy(Comparator.comparing(Employee::getSalary))))
                .entrySet().stream().collect(Collectors.toMap(Map.Entry::getKey, e->e.getValue().get().getName())));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.flatMapping(e-> e.getPermissions().stream().map(String::toUpperCase), Collectors.toSet()))));
        System.out.println(employees.stream().collect(Collectors.groupingBy(Employee::getGender, Collectors.filtering(e-> e.getPermissions().contains("GlobalAdmin"),Collectors.toList()))));
        System.out.println(employees.stream().collect(Collectors.partitioningBy(e-> e.getPermissions().contains("GlobalAdmin"))));
    }
}


