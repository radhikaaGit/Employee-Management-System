package com.example.employecrud.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employecrud.models.EmployeModel;

public interface EmployeRepo extends JpaRepository<EmployeModel, Long> {

    
} 
