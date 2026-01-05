package com.hbk.test.springboot.qualifier;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class GPayPaymentService implements IPaymentService {

    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("payment processed in Gpay");
    }
}
