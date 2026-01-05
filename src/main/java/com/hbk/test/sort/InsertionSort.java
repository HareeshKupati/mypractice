package com.hbk.test.sort;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class InsertionSort {
    public static void main(String[] args) {
        List list = new LinkedList(Arrays.asList(1,5,4,3, 1, 0, 10, 2,2,6));
        System.out.println("before sort " + list);
        sort(list);
        System.out.println("after sort " + list);
    }

    public static <T extends Comparable> void sort(List<T> list) {
        for (int i = 1; i< list.size(); i++){
            T temp = list.get(i);
            int j= i-1;
            while (j>=0){
                if(temp.compareTo(list.get(j)) == -1){
                    list.set(j +1, list.get(j));
                    j--;
                } else {
                    break;
                }

            }
            list.set(j+1, temp);
            System.out.println(list);
        }
    }
}
