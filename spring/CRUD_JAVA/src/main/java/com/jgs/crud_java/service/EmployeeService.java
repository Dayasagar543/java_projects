package com.jgs.crud_java.service;

import com.jgs.crud_java.entity.Employee;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public interface EmployeeService {
 public Employee createEmployee(Employee employee);
 public Employee updateEmployee(Employee employee);
 public Employee deleteEmployee(Employee employee);
 public List<Employee> findAll();
 public Employee findById(Integer id);

}
