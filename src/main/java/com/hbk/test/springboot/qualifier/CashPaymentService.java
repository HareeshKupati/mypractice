package com.hbk.test.springboot.qualifier;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@Primary
public class CashPaymentService implements IPaymentService {

    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("payment processed in cash");
    }
}
