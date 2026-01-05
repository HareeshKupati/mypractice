package com.hbk.test.decorator;

import java.math.BigDecimal;

public class VegPizza implements BasePizza {
    @Override
    public BigDecimal getPrice() {
        return new BigDecimal(120);
    }
}
