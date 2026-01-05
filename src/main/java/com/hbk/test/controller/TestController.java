package com.hbk.test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("test")
    public String test(){
        return "Welcome To Test Service";
    }

    @GetMapping("test/1")
    public String test1(){
        return "Welcome To Test Service";
    }



}
