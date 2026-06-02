package com.example.springboot_mongodb_demo.service;

import com.example.springboot_mongodb_demo.entity.Employee;
import com.example.springboot_mongodb_demo.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    // CREATE - Add a new employee
    public Employee createEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }
    
    // READ - Get all employees
    public List<Employee> getAllEmployees() {
        return employeeRepository.findAll();
    }
    
    // READ - Get employee by ID
    public Optional<Employee> getEmployeeById(String id) {
        return employeeRepository.findById(id);
    }
    
    // READ - Get employee by empId
    public Optional<Employee> getEmployeeByEmpId(Integer empId) {
        return employeeRepository.findByEmpId(empId);
    }
    
    // READ - Get employees by department
    public List<Employee> getEmployeesByDepartment(String department) {
        return employeeRepository.findByDepartment(department);
    }
    
    // READ - Get employees by first name
    public List<Employee> getEmployeesByFirstName(String firstName) {
        return employeeRepository.findByNameFirst(firstName);
    }
    
    // READ - Get active employees
    public List<Employee> getActiveEmployees() {
        return employeeRepository.findByIsActive(true);
    }
    
    // READ - Get employees with salary greater than specified amount
    public List<Employee> getEmployeesBySalaryGreaterThan(Long salary) {
        return employeeRepository.findBySalaryGreaterThan(salary);
    }
    
    // UPDATE - Update an existing employee
    public Optional<Employee> updateEmployee(String id, Employee employeeDetails) {
        Optional<Employee> optionalEmployee = employeeRepository.findById(id);
        if (optionalEmployee.isPresent()) {
            Employee employee = optionalEmployee.get();
            
            if (employeeDetails.getEmpId() != null) {
                employee.setEmpId(employeeDetails.getEmpId());
            }
            if (employeeDetails.getName() != null) {
                employee.setName(employeeDetails.getName());
            }
            if (employeeDetails.getTitle() != null) {
                employee.setTitle(employeeDetails.getTitle());
            }
            if (employeeDetails.getDepartment() != null) {
                employee.setDepartment(employeeDetails.getDepartment());
            }
            if (employeeDetails.getSalary() != null) {
                employee.setSalary(employeeDetails.getSalary());
            }
            if (employeeDetails.getHireDate() != null) {
                employee.setHireDate(employeeDetails.getHireDate());
            }
            if (employeeDetails.getContact() != null) {
                employee.setContact(employeeDetails.getContact());
            }
            if (employeeDetails.getSkills() != null) {
                employee.setSkills(employeeDetails.getSkills());
            }
            if (employeeDetails.getAddress() != null) {
                employee.setAddress(employeeDetails.getAddress());
            }
            if (employeeDetails.getIsActive() != null) {
                employee.setIsActive(employeeDetails.getIsActive());
            }
            
            employeeRepository.save(employee);
        }
        return optionalEmployee;
    }
    
    // DELETE - Delete an employee by ID
    public boolean deleteEmployee(String id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
            return true;
        }
        return false;
    }
    
    // DELETE - Delete all employees
    public void deleteAllEmployees() {
        employeeRepository.deleteAll();
    }
    
    // COUNT - Get total number of employees
    public long getTotalEmployeeCount() {
        return employeeRepository.count();
    }
}

