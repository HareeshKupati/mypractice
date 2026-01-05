package com.hbk.test.sort;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class SelectionSort {

    public static void main(String[] args) {
        List list = new LinkedList(Arrays.asList(1,5,4,3, 1, 0, 10, 2,2,6));
        System.out.println("before sort " + list);
        sort(list);
        System.out.println("after sort " + list);
    }

    public static <T extends Comparable> void sort(List<T> list) {
        for (int i = 0; i < list.size()-1; i++) {
            T min = list.get(i);
            int index = i;
            for (int j = i + 1; j < list.size(); j++) {
                if(list.get(j).compareTo(min) < 0){
                    index = j;
                    min = list.get(j);
                }
            }
            list.set(index, list.get(i));
            list.set(i, min);
        }
    }
}
