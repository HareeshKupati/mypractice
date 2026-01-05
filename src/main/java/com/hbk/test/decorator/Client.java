package com.hbk.test.decorator;

public class Client {
    public static void main(String[] args) {
        BasePizza vegPizza = new ExtraCheeze(new ExtraCheeze(new ExtraPanneer(new VegPizza())));
        System.out.println(vegPizza.getPrice());

        BasePizza nonVegPizza = new ExtraCheeze(new ExtraPanneer(new NonVegPizza()));
        System.out.println(nonVegPizza.getPrice());


    }
}
