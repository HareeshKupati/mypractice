package com.hbk.test.decorator;

import java.math.BigDecimal;

public class ExtraCheeze extends PizzaDecorator {
    public ExtraCheeze(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal(10).add(basePizza.getPrice());
    }
}
