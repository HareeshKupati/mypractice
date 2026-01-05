package com.hbk.test.proxy;

public class EmployeeProxy implements IEmployee {

    Employee employee;

    public EmployeeProxy(Employee employee){
        this.employee = employee;
    }


    @Override
    public String getName() {
        return employee.getName();
    }

    @Override
    public String getUsername() {
        return employee.getUsername();
    }

    @Override
    public String getPassword() {
        System.out.println("password is encoded");
        return "********";
    }
}
