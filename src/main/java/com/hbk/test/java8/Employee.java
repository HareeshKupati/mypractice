package com.hbk.test.java8;

import java.util.List;

public class Employee {
    private Integer id;
    private String name;
    private String department;

    private Integer salary;

    private String gender;

    private List<String> permissions;

    private Employee() {

    }

    public static Employee of(Integer id, String name, String department, Integer salary, String gender, List<String> permissions) {
        Employee employee = new Employee();
        employee.id = id;
        employee.department = department;
        employee.name = name;
        employee.salary = salary;
        employee.gender = gender;
        employee.permissions = permissions;
        return employee;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public Integer getSalary() {
        return salary;
    }

    public String getGender() {
        return gender;
    }

    public List<String> getPermissions() {
        return permissions;
    }

    @Override
    public String toString() {
        return new StringBuilder("{")
                .append("id:").append(id).append(",")
                .append("name:").append(name).append(",")
                .append("department:").append(department).append(",")
                .append("gender:").append(gender).append(",")
                .append("permissions:").append(permissions).append(",")
                .append("salary:").append(salary).append("}")
                .toString();
    }
}
