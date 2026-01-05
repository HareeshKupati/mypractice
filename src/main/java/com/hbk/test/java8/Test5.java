package com.hbk.test.java8;

import java.util.ArrayList;
import java.util.stream.Collectors;

public class Test5 {
    public static void main(String[] args) {
        System.out.println(Test4.employees.stream().collect(Collectors.partitioningBy(e-> e.getDepartment().equals("DEV"), Collectors.toCollection(ArrayList::new))));
        System.out.println(Test4.employees.stream().collect(Collectors.partitioningBy(e-> e.getGender().equals("Male"))));
        System.out.println(Test4.employees.stream().collect(Collectors.partitioningBy(e->e.getSalary().compareTo(Integer.valueOf(3000)) == 1, Collectors.toCollection(ArrayList::new))));
    }
}
