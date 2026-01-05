package com.hbk.test.sort;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class BubbleSort {
    public static void main(String[] args) {
        List list = new LinkedList(Arrays.asList(1,2,3,4,5,6));
        System.out.println("before sort " + list);
        sort(list);
        System.out.println("after sort " + list);
    }

    public static <T extends Comparable> void sort(List<T> list) {
        int round = 1;
        boolean sorted = false;
        while (round < list.size() && !sorted) {
            sorted = true;
            for (int i = 0; i < list.size() - round; i++) {
                if (list.get(i).compareTo(list.get(i + 1)) == 1) {
                    T temp = list.get(i);
                    list.set(i, list.get(i + 1));
                    list.set(i + 1, temp);
                    sorted = false;
                }
                System.out.println(round + "  " + list);
            }
            round++;
        }
    }
}
