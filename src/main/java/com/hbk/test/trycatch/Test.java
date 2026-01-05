package com.hbk.test.trycatch;

public class Test {
    public static void main(String[] args) {
        try {
            int i = 10 / 0;
        } catch(ArithmeticException e){
            System.out.println("Arithmetic Exception");
            throw new RuntimeException();
        } catch(RuntimeException e){
            System.out.println("Runtime Exception");
            throw e;
        } catch (Exception e) {
            System.out.println("Exception");
        }
    }
}
