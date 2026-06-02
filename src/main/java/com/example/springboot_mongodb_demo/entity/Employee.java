package com.example.springboot_mongodb_demo.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

@Document(collection = "employee")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    
    @Id
    private String id;
    
    private Integer empId;
    
    private Name name;
    
    private String title;
    
    private String department;
    
    private Long salary;
    
    private LocalDateTime hireDate;
    
    private Contact contact;
    
    private List<String> skills;
    
    private Address address;
    
    private Boolean isActive;
}
