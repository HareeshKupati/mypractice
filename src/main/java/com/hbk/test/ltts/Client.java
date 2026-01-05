package com.hbk.test.ltts;

import java.util.*;
import java.util.stream.Collectors;

public class Client {

    static List<CallRecord> callLogs = Arrays.asList(
            new CallRecord("9876543210", "9123456780", 120),
            new CallRecord("9876543210", "9988776655", 60),
            new CallRecord("9876543210", "9123456780", 30),
            new CallRecord("9123456780", "9112233445", 90),
            new CallRecord("9876543210", "9112233445", 90),
            new CallRecord("9988776655", "9123456780", 45),
            new CallRecord("9876543210", "9112233445", 90)
    );
    public static void main(String[] args) {
        List<String> result = topContacts(callLogs, "9876543210");
        System.out.println(result);
        List<String> a = Arrays.asList("Hari", null, "Sai");
        a.stream().filter(Objects::nonNull).sorted().forEach(System.out::println);



    }

    private static List<String> topContacts(List<CallRecord> callLogs, String s) {
        return callLogs.stream()
                .filter(e ->  e.getCaller().equals(s))
                .collect(Collectors.toMap(CallRecord::getReceiver,
                        e-> new Pair<>(1, e.getDuration()),
                        (o, n)-> new Pair(o.getFirst()+n.getFirst(), o.getSecond()+n.getSecond())))
                .entrySet().stream()
                .sorted( Map.Entry.comparingByValue(Comparator.comparing(p-> ((Integer)((Pair)p).getFirst()))
                        .thenComparing(p-> ((Integer)((Pair)p).getSecond())).reversed()))
                .peek(System.out::println)
                .map(Map.Entry::getKey)
                .collect(Collectors.toList());

    }


}
