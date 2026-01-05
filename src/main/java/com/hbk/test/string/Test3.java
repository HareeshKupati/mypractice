package com.hbk.test.string;

public class Test3 {
    public static void main(String[] args) {
        String s1 = new String("Gubbu");
        String s2 = new String("Gubbu");
        System.out.println(s1==s2);
        String s3 = "Gubbu";
        System.out.println(s1==s3);
        s1= s1.intern();
        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        s2 = s2.intern();
        System.out.println(s1==s2&& s2==s3);
    }
}
