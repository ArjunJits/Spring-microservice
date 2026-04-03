package com.learn.app.service;

import com.learn.app.dto.Employee;

import java.util.List;

public interface EmployeeService {
    Employee saveEmployee(Employee e);

    Employee getEmployeeByID(Integer id);

    List<Employee> getAllEmployeeList();

    String deleteEmployeeById(Integer id);
}
