package com.hbk.test.springboot.qualifier;


import java.math.BigDecimal;

public interface IPaymentService {

    void processPayment(BigDecimal amount);
}
