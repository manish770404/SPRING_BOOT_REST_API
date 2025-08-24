package com.shishodia.basic.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.shishodia.basic.dao.EmployeeDao;
import com.shishodia.basic.entity.Employee;
import com.shishodia.basic.exeption.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeDao employeeDao;

    //CREATE
    @Override
    public String addRecord(Employee employee) {
        employeeDao.save(employee);
        return "Record Added Successfully!";
    }

    //READ ALL
    @Override
    public List<Employee> getAllEmployees() {
        return employeeDao.findAll();
    }

    // READ by ID
//    @Override
//    public Employee findRecord(Integer empNo) {
//        Optional<Employee> emp = employeeDao.findById(empNo);
//        return emp.orElse(null); // agar nahi mila to null return karega
//    }
    
    
    
    @Override
    public Employee findRecord(Integer empNo) {
        return employeeDao.findById(empNo).orElseThrow(()-> new ResourceNotFoundException("Employee with empNo"+ empNo+"not found"));
    }


    //UPDATE
    @Override
    public String updateRecord(Integer empNo, Employee employee) {
        Optional<Employee> existingEmp = employeeDao.findById(empNo);

        if (existingEmp.isPresent()) {
            Employee emp = existingEmp.get();
            emp.setEmpName(employee.getEmpName());
            emp.setEmpSal(employee.getEmpSal());
            employeeDao.save(emp);
            return "Record Updated Successfully!";
        } else {
            return "Employee with ID " + empNo + " not found!";
        }
    }

    //DELETE
//    @Override
//    public String removeRecord(Integer empNo) {
//        if (employeeDao.existsById(empNo)) {
//            employeeDao.deleteById(empNo);
//            return "Record Deleted Successfully!";
//        } else {
//            return "Employee with ID " + empNo + " not found!";
//        }
    
    
    @Override
    public String removeRecord(Integer empNo) {
        if (employeeDao.existsById(empNo)) {
            employeeDao.deleteById(empNo);
            return "Object Deleted";
        } else {
            throw new ResourceNotFoundException("Employee with empNo = " + empNo + " not found");
        }
    }
    
    //public String removeRecord (Integer empNo)
    // { if (employeeDao.existById(empNo)) {
    //    employeeDao.deleteById(empNo)) ; return "Object Deleted";  } else {throw new ResourceNotFoundException("Employee with empNo =" +empNo
    
    
    }

