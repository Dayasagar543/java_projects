package com.jgs.crud_java.service;

import com.jgs.crud_java.entity.Employee;
import com.jgs.crud_java.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeServiceImp implements EmployeeService {
    @Autowired
    EmployeeRepository repo;
    public Employee createEmployee(Employee employee) {
        return repo.save(employee);
    }


    public Employee updateEmployee(Employee employee) {
        return null;
    }

    @Override
    public Employee deleteEmployee(Employee employee) {
        return null;
    }

    @Override
    public List<Employee> findAll() {
        return repo.findAll();
    }

    @Override
    public Employee findById(Integer id) {
        return repo.findById(id).orElse(null);
    }


}
