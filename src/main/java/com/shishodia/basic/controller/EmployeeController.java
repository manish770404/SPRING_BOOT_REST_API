package com.shishodia.basic.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.shishodia.basic.entity.Employee;
import com.shishodia.basic.service.EmployeeService;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    //  for CREATE
    @PostMapping
    public String addRecord(@RequestBody Employee employee) {
        return employeeService.addRecord(employee);
    }

    //  f or READ all
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }

    // for READ one by ID
    @GetMapping("/{empNo}")
    public Employee findRecord(@PathVariable Integer empNo) {
        return employeeService.findRecord(empNo);
    }

    // for UPDATE
    @PutMapping("/{empNo}")
    public String updateRecord(@PathVariable Integer empNo, @RequestBody Employee employee) {
        return employeeService.updateRecord(empNo, employee);
    }

    // for DELETE
    @DeleteMapping("/{empNo}")
    public String removeRecord(@PathVariable Integer empNo) {
        return employeeService.removeRecord(empNo);
    }
}
