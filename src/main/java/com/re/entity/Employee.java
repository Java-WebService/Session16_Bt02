package com.re.entity;

public class Employee {
    private static int nextId = 1;
    private int id;
    private String fullName;
    private Double salary;


    public Employee(String fullName, Double salary) {
        this.id = nextId++;
        this.fullName = fullName;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
