package com.hbk.test.springboot.qualifier;

import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class PhonePePaymentService implements IPaymentService {
    @Override
    public void processPayment(BigDecimal amount) {
        System.out.println("payment processed in phonepe");
    }
}
