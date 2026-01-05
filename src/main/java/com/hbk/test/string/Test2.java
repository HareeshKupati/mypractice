package com.hbk.test.string;

import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Test2 {
    public static void main(String[] args) {
        String s = "This is Hareesh Kupate.";
        System.out.println(s.toLowerCase());
        Stream.of(s.toCharArray()).forEach(System.out::println);
        System.out.println("ends with . "+s.endsWith("."));
        System.out.println("Starts with T "+s.startsWith("T"));
        System.out.println("ends with space "+s.endsWith(" "));
        System.out.println("Starts with space "+s.startsWith(" "));
        System.out.println(s.subSequence(3, 6));
        s.codePoints().forEach(System.out::println);
        System.out.println((int)'T');
        System.out.println((int)'h');
    }
}
