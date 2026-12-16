package com.example.CampusService.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CampusService.Model.DepartmentEnity;
import com.example.CampusService.Service.DepartmentService;

@RestController
public class DepartmentController {
    private DepartmentService service;
    public DepartmentController(DepartmentService service){
        this.service=service;
    }
    @PostMapping({"/inser", "/api/departments"})
    public  DepartmentEnity inser(@RequestBody DepartmentEnity info){
        return service.insert(info);
    }
    @GetMapping("/api/departments")
    public List<DepartmentEnity> getAll(){
        return service.getAll();
    }
    @GetMapping("/getDep/{dep}")
   public List<DepartmentEnity> getByDep(@PathVariable String dep){
    return service.getByDepartment(dep);
   }
   @GetMapping("/getDepartmentById/{id}")
   public DepartmentEnity getById(@PathVariable int id){
    return  service.getById(id);
   }
   @PutMapping("/update/{id}")
   public DepartmentEnity updateById(@PathVariable int id ,
        @RequestBody DepartmentEnity info){
            return service.updateById(id, info);
        }
    @DeleteMapping("/delete/{id}")
    public  String deleteById(@PathVariable int id){
        try {
            service.deleteById(id);
            return "delete";
        } catch (Exception e) {
            return "error";
        }
    }
}
