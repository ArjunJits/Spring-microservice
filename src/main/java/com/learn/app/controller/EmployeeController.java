package com.learn.app.controller;

import com.learn.app.dto.Employee;
import com.learn.app.service.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class EmployeeController {
    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @GetMapping("/all")
    public List<Employee> getAllEmployee() {
        List<Employee> emplist = employeeService.getAllEmployeeList();
        return emplist;
    }
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Integer id) {
        //good job arjun
        Employee emp = employeeService.getEmployeeByID(id);
        return emp;
    }

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee e) {
        Employee e1 = employeeService.saveEmployee(e);
        return e1;
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        var msg = employeeService.deleteEmployeeById(id);
        return msg;
    }


}
