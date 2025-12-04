package com.jgs.crud_java.controller;


import com.jgs.crud_java.entity.Employee;
import com.jgs.crud_java.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employee")
public class Employeecontroller {
    @Autowired
    EmployeeService service;
    @PostMapping ("/save")
    public Employee saveEmployee(@RequestBody Employee employee) {

        return service.createEmployee(employee);
    }
    @GetMapping("/getemployees")
    public List<Employee> findAll() {
        return service.findAll();
    }
    @GetMapping("/getemployee/{id}")
    public  Employee getEmployee(@PathVariable Integer id) {
        return service.findById(id);
    }
}
