package com.learn.app.controller;

import com.learn.app.dto.Employee;
import com.learn.app.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1")
public class EmployeeController {
    private EmployeeService employeeService;
    private final Logger log = LoggerFactory.getLogger(EmployeeController.class);
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }
    @GetMapping("/all")
    public List<Employee> getAllEmployee() {
        log.info(" Employee list invoked ");
        List<Employee> emplist = employeeService.getAllEmployeeList();
        return emplist;
    }
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Integer id) {
        //good job arjun
        log.info(" Employee by Id invoked {} " + id);
        Employee emp = employeeService.getEmployeeByID(id);
        return emp;
    }

    @PostMapping("/add")
    public Employee addEmployee(@RequestBody Employee e) {
        log.info(" Employee insert invoked " + e.toString());
        Employee e1 = employeeService.saveEmployee(e);
        return e1;
    }

    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Integer id) {
        log.info(" Employee DEL Id invoked {} " + id);
        var msg = employeeService.deleteEmployeeById(id);
        return msg;
    }


}
