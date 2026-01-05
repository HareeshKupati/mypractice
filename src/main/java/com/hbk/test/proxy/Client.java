package com.hbk.test.proxy;

public class Client {

    public static void main(String[] args) {
        EmployeeProxy employeeProxy = new EmployeeProxy(new Employee("Hareesh", "hbkupati", "1111"));
        System.out.println("Name: "+employeeProxy.getName());
        System.out.println("Username: "+employeeProxy.getUsername());
        System.out.println("Password: "+employeeProxy.getPassword());
    }
}
