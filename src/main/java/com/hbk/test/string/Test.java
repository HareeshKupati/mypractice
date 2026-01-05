package com.hbk.test.string;

public class Test {
    public static void main(String[] args) {
        String s1 = new String("TAT");
        String scp = s1.intern();
        String s2 = new String("TAT");
        String s3 = "TAT";
        String s4 = "TAT";
        System.out.println(s1==s2);
        System.out.println(s3==s4);
        System.out.println(s1==s3);
        System.out.println(s2==s3);
        System.out.println(s1==scp);
        System.out.println(s2==scp);
        System.out.println(s3==scp);
        System.out.println(s4==scp);
    }
}
