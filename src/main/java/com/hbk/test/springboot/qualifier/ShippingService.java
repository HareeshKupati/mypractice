package com.hbk.test.springboot.qualifier;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class ShippingService {

    @Autowired
    @Qualifier("GPayPaymentService")
    IPaymentService paymentService;

    @PostConstruct
    public void init(){
        System.out.println("Shipping Service initialized");
        System.out.println("Payment service : "+paymentService);
    }
}
