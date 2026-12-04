package com.example.employecrud.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.employecrud.models.EmployeModel;
import com.example.employecrud.repo.EmployeRepo;

@RestController 
@CrossOrigin ("*")
public class EmployeController {
    

   private final EmployeRepo repo;

   public  EmployeController(EmployeRepo repo){   
      this.repo=repo;   
   }
    

   @GetMapping ("/api/employe")
   public List<EmployeModel> getEmploye()
   {
    return repo.findAll();
   }
}
