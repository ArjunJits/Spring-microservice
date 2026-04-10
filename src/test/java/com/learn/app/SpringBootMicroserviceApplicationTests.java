// src/test/java/com/learn/app/SpringBootMicroserviceApplicationTests.java
package com.learn.app;

import com.learn.app.controller.EmployeeController;
import com.learn.app.dto.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class SpringBootMicroserviceApplicationTests {

    @Autowired
    private EmployeeController employeeController;

    private Employee testEmployee;

    @BeforeEach
    void setUp() {
        // id is null for new employee, set name and email as required
        testEmployee = new Employee(1, "Test User", 100.0);
    }

    @Test
    void contextLoads() {
        assertNotNull(employeeController, "EmployeeController should be autowired");
    }

    @Test
    void testGetAllEmployee() {
        List<Employee> employees = employeeController.getAllEmployee();
        assertNotNull(employees, "Employee list should not be null");
    }

    @Test
    void testAddEmployee() {
        Employee saved = employeeController.addEmployee(testEmployee);
        assertNotNull(saved, "Saved employee should not be null");
        assertEquals("Test User", saved.name());
    }

    @Test
    void testGetEmployee() {
        Employee saved = employeeController.addEmployee(testEmployee);
        assertNotNull(saved.id(), "Saved employee ID should not be null");
        Employee fetched = employeeController.getEmployee(saved.id());
        assertNotNull(fetched, "Fetched employee should not be null");
        assertEquals(saved.id(), fetched.id());
    }

//    @Test
//    void testDeleteEmployee() {
//        Employee saved = employeeController.addEmployee(testEmployee);
//        assertNotNull(saved.id(), "Saved employee ID should not be null");
//        String result = employeeController.deleteEmployee(saved.id());
//        assertEquals("Deleted", result, "Delete result should be 'Deleted'");
//    }

//    @Test
//    void testGetEmployeeNotFound() {
//        Employee fetched = employeeController.getEmployee(-1); // Assuming -1 does not exist
//        assertNull(fetched, "Should return null for non-existent employee");
//    }

    // Only include this test if updateEmployee exists in EmployeeController
    /*
    @Test
    void testUpdateEmployee() {
        Employee saved = employeeController.addEmployee(testEmployee);
        assertNotNull(saved.id(), "Saved employee ID should not be null");
        Employee updatedEmployee = new Employee(saved.id(), "Updated Name", saved.email());
        Employee updated = employeeController.updateEmployee(saved.id(), updatedEmployee);
        assertNotNull(updated);
        assertEquals("Updated Name", updated.name());
    }
    */
}