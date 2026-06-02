package com.example.springboot_mongodb_demo.controller;

import com.example.springboot_mongodb_demo.entity.Employee;
import com.example.springboot_mongodb_demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    
    @Autowired
    private EmployeeService employeeService;
    
    // CREATE - Add a new employee
    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
        Employee createdEmployee = employeeService.createEmployee(employee);
        return new ResponseEntity<>(createdEmployee, HttpStatus.CREATED);
    }
    
    // READ - Get active employees (specific endpoint first)
    @GetMapping("/active")
    public ResponseEntity<List<Employee>> getActiveEmployees() {
        List<Employee> employees = employeeService.getActiveEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    // READ - Get count (specific endpoint)
    @GetMapping("/count")
    public ResponseEntity<Long> getTotalEmployeeCount() {
        long count = employeeService.getTotalEmployeeCount();
        return new ResponseEntity<>(count, HttpStatus.OK);
    }
    
    // READ - Get employee by empId (specific endpoint)
    @GetMapping("/empid/{empId}")
    public ResponseEntity<Employee> getEmployeeByEmpId(@PathVariable Integer empId) {
        Optional<Employee> employee = employeeService.getEmployeeByEmpId(empId);
        return employee.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // READ - Get employees by department (specific endpoint)
    @GetMapping("/department/{department}")
    public ResponseEntity<List<Employee>> getEmployeesByDepartment(@PathVariable String department) {
        List<Employee> employees = employeeService.getEmployeesByDepartment(department);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    // READ - Get employees by first name (specific endpoint)
    @GetMapping("/firstname/{firstName}")
    public ResponseEntity<List<Employee>> getEmployeesByFirstName(@PathVariable String firstName) {
        List<Employee> employees = employeeService.getEmployeesByFirstName(firstName);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    // READ - Get employees with salary greater than specified amount (specific endpoint)
    @GetMapping("/salary/{salary}")
    public ResponseEntity<List<Employee>> getEmployeesBySalaryGreaterThan(@PathVariable Long salary) {
        List<Employee> employees = employeeService.getEmployeesBySalaryGreaterThan(salary);
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    // READ - Get all employees (generic endpoint last)
    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        return new ResponseEntity<>(employees, HttpStatus.OK);
    }
    
    // READ - Get employee by ID (generic endpoint last)
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable String id) {
        Optional<Employee> employee = employeeService.getEmployeeById(id);
        return employee.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // UPDATE - Update an existing employee
    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable String id, @RequestBody Employee employeeDetails) {
        Optional<Employee> employee = employeeService.updateEmployee(id, employeeDetails);
        return employee.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // DELETE - Delete an employee by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable String id) {
        boolean deleted = employeeService.deleteEmployee(id);
        if (deleted) {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    // DELETE - Delete all employees
    @DeleteMapping
    public ResponseEntity<Void> deleteAllEmployees() {
        employeeService.deleteAllEmployees();
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

