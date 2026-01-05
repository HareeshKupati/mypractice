package com.hbk.test.decorator;

import java.math.BigDecimal;

public class ExtraPanneer extends PizzaDecorator{

    public ExtraPanneer(BasePizza basePizza) {
        super(basePizza);
    }

    @Override
    public BigDecimal getPrice() {
        return new BigDecimal("30").add(basePizza.getPrice());
    }
}
