package com.hbk.test.ds.linkedlist;

import java.util.*;
import java.util.LinkedList;
import java.util.stream.Collectors;

public class LongestSubString {
    public static void main(String[] args) {
        String s = "krishnahareeshkupate";
        System.out.println(s);
        System.out.println(longestSubString(s));
    }

    public static String longestSubString(String s) {
        char[] chars = s.toCharArray();
        String ret = "";
        int startIndex =0;
        int endIndex = chars.length;
        Map<Character, Integer> map = new HashMap();
        for (int i = 0; i <chars.length; i++) {
            if(map.get(chars[i]) == null){
                map.put(chars[i], i);
            } else {
                endIndex = i;
                if(map.size() > ret.length()){
                    ret = s.substring(startIndex, endIndex);
                }
                i = map.get(chars[i]);
                startIndex = i + 1;
                map.clear();
            }
        }
        if(map.size() > ret.length()){
            ret = s.substring(startIndex, chars.length);
        }
        return ret;
    }
}
