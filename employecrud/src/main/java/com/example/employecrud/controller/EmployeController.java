package com.example.employecrud.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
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


   @PostMapping ("/api/employe")
   public EmployeModel addEmploye(@RequestBody EmployeModel employe){
      return repo.save(employe); 
   }


   @PutMapping ("/api/employe/{id}")
   public EmployeModel updateEmploye(@PathVariable Long id, @RequestBody EmployeModel newEmploye)
   {

      EmployeModel oldEmploye = repo.findById(id).orElse(null);

      if(oldEmploye==null)
      {
         return null;
      }
      oldEmploye.setName(newEmploye.getName());
      oldEmploye.setDepartment(newEmploye.getDepartment());
      oldEmploye.setSalary(newEmploye.getSalary());

      return repo.save(oldEmploye);
         
   }

   @DeleteMapping("/api/employe/{id}")
   public String deleteMapiing(@PathVariable Long id)
   {
      if(!repo.existsById(id))
      {
        return "employe not found";

      }
      repo.deleteById(id);
      return "employee deleted sucessfully";
   }
}
