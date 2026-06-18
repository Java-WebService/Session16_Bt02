package com.re.controller;

import com.re.entity.Employee;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    private List<Employee> employees;

    public EmployeeController() {
        employees = new ArrayList<>();

        employees.add(new Employee("Kôn Văn Liền", 1000000000.0));
        employees.add(new Employee("Đù Văn Linh", 1000000000.0));
        employees.add(new Employee("Trần Võ Hữu Tày", 1000000000.0));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees(){
        return ResponseEntity.ok(employees);
    }
}
