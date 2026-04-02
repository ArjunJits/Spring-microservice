package com.learn.app.service;

import com.learn.app.dto.Employee;
import com.learn.app.exceptions.EmployeeNotFoundException;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EmployeeServiceImpl implements EmployeeService{
   private List<Employee> emp= new ArrayList<>() ;

    @Override
    public Employee saveEmployee(Employee e) {
        emp.add(e);
        return e;
    }

    @Override
    public Employee getEmployeeByID(Integer id) {
     Employee e=   emp.stream().filter(e1->e1.empId()==id)
                 .findFirst()
                 .orElseThrow(() ->new EmployeeNotFoundException("Emp not found" +id));
     return e;
    }

    @Override
    public List<Employee> getAllEmployeeList() {
        List<Employee> list=emp;
        return list;
    }
}
