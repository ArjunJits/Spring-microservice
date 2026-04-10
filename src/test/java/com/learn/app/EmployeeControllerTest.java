// src/test/java/com/learn/app/controller/EmployeeControllerTest.java
package com.learn.app;

import com.learn.app.controller.EmployeeController;
import com.learn.app.dto.Employee;
import com.learn.app.service.EmployeeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class EmployeeControllerTest {

    private EmployeeService employeeService;
    private EmployeeController employeeController;

    @BeforeEach
    void setUp() {
        employeeService = mock(EmployeeService.class);
        employeeController = new EmployeeController(employeeService);
    }

    @Test
    void testGetAllEmployee() {
        List<Employee> mockList = Arrays.asList(new Employee(), new Employee());
        when(employeeService.getAllEmployeeList()).thenReturn(mockList);

        List<Employee> result = employeeController.getAllEmployee();

        assertEquals(2, result.size());
        verify(employeeService, times(1)).getAllEmployeeList();
    }

    @Test
    void testGetEmployee() {
        Employee mockEmployee = new Employee();
        when(employeeService.getEmployeeByID(1)).thenReturn(mockEmployee);

        Employee result = employeeController.getEmployee(1);

        assertNotNull(result);
        verify(employeeService, times(1)).getEmployeeByID(1);
    }

    @Test
    void testAddEmployee() {
        Employee input = new Employee();
        Employee saved = new Employee();
        when(employeeService.saveEmployee(input)).thenReturn(saved);

        Employee result = employeeController.addEmployee(input);

        assertNotNull(result);
        verify(employeeService, times(1)).saveEmployee(input);
    }

    @Test
    void testDeleteEmployee() {
        when(employeeService.deleteEmployeeById(1)).thenReturn("Deleted");

        String result = employeeController.deleteEmployee(1);

        assertEquals("Deleted", result);
        verify(employeeService, times(1)).deleteEmployeeById(1);
    }
}