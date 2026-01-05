package com.hbk.test.decorator;

import java.math.BigDecimal;

public class NonVegPizza implements BasePizza {
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal(150);
    }
}
