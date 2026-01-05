package com.hbk.test.search;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class SearchUtils {

    public static <T> boolean linearSearch(List<T> list, T search) {

        for (T t : list) {
            if (t.equals(search)) {
                return true;
            }
        }
        return false;
    }

    public static <T extends Comparable> boolean binarySearch(List<T> list, T search) {
        int i = 0, j = list.size() - 1, mid;
        while (i <= j) {
            mid = (i + j) / 2;
            if (search.compareTo(list.get(mid)) == 0) {
                return true;
            }
            if (search.compareTo(list.get(mid)) == -1) {
                j = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        return false;

    }

    public static void main(String[] args) {
        List<String> stringList = Arrays.asList("Hareesh", "Soumya", "Krishna");
        System.out.println(linearSearch(stringList, ""));
        System.out.println(linearSearch(stringList, "Krishna"));
        System.out.println(linearSearch(stringList, "Manish"));
        LinkedList linkedList = new LinkedList(Arrays.asList(1, 2, 3, 4, 5, 6));
        System.out.println(linkedList);
        for (int i = 0, j = linkedList.size() - 1; i < j; i++, j--) {
            Object temp = linkedList.get(i);
            linkedList.set(i, linkedList.get(j));
            linkedList.set(j, temp);

        }

        System.out.println(linkedList);
        System.out.println(linearSearch(null, "Soumya"));
    }
}
