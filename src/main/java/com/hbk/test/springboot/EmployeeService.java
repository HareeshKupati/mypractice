package com.hbk.test.springboot;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.stereotype.Component;

@Component
public class EmployeeService implements InitializingBean, DisposableBean {

    public EmployeeService(PaymentService paymentService){
        System.out.println("EmployeeService Constructor " + paymentService.getClass());
        this.paymentService = paymentService;
    }

    PaymentService paymentService;

    @Override
    public void afterPropertiesSet() throws Exception {
        System.out.println(this + " afterPropertiesSet");
    }

    @PostConstruct
    public void postConstruct(){
        System.out.println(this + " postConstruct");
    }

    @PreDestroy
    public void preDestroy(){
        System.out.println(this + " preDestroy");
    }

    @Override
    public void destroy() throws Exception {
        System.out.println(this + " destroy");
    }

}
