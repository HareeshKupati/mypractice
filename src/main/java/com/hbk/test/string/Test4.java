package com.hbk.test.string;

public class Test4 {
    public static void main(String[] args) {
        String s = "13453";
        int result = 0;
        for(int i=0; i<s.length();i++){
            char c = s.charAt(i);
            if('0' <= c && '9'>= c) {
                result = (result * 10) + (c -'0');
            }
        }
        System.out.println(result == Integer.valueOf(s));
        System.out.println(s);
        System.out.println(result);
    }
}
