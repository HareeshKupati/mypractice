package com.hbk.test.decorator;

public abstract class PizzaDecorator implements BasePizza {
    protected BasePizza basePizza;

    public PizzaDecorator(BasePizza basePizza) {
        this.basePizza = basePizza;
    }
}
