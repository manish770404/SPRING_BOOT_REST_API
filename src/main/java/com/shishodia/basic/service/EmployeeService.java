package com.shishodia.basic.service;

import com.shishodia.basic.entity.Employee;
import java.util.List;

public interface EmployeeService {
    String addRecord(Employee employee);       // Create
    List<Employee> getAllEmployees();          // Read all
    Employee findRecord(Integer empNo);        // Read one
    String updateRecord(Integer empNo, Employee employee); // Update
    String removeRecord(Integer empNo);        // Delete
}
