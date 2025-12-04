package com.jgs.rest_api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class EmployeeController {
    @GetMapping("/employee")
    public  Employee getEmployee() {
        return  new Employee(21,"RADHIKA","DJTILLU","djtillu@gmail.com","radhikatillu","male");
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        List<Employee> employees = new ArrayList<>();
        employees.add( new Employee(1,"navtej","thamera","navtej@gmail.com","dameranavjte","male"));
        employees.add( new Employee(2,"sungadha","gyara","sugandha@gmail.com","sungandhagyra","female"));
        employees.add( new Employee(3,"naveen","gyara","naveen@gmail.com","naveengyara","male"));
        employees.add( new Employee(4,"karre","barre","barre@gmail.com","barrekarre","male"));
        employees.add( new Employee(5,"pravalika","jannu","jannu@gmail.com","pravalikajannu","male"));
        return   employees;
    }
}


