package com.example.springboot_mongodb_demo.repository;

import com.example.springboot_mongodb_demo.entity.Employee;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee, String> {
    
    Optional<Employee> findByEmpId(Integer empId);
    
    List<Employee> findByDepartment(String department);
    
    List<Employee> findByNameFirst(String firstName);
    
    List<Employee> findByIsActive(Boolean isActive);
    
    List<Employee> findBySalaryGreaterThan(Long salary);
}

