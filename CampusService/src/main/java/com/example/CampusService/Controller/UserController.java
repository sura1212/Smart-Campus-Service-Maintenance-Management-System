package com.example.CampusService.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CampusService.Model.UserEnity;
import com.example.CampusService.Service.UserService;

@RestController
public class UserController {
    private UserService service;
    public UserController(UserService service){
        this.service=service;
    }
    @PostMapping({"/info", "/api/users"})
    public UserEnity Insert(@RequestBody UserEnity daate){
        return service.Insert(daate);

    }
    @GetMapping({"/getAll", "/api/users"})
    public List<UserEnity> getAll(){
        return  service.getAll();
    }
    @GetMapping("/api/users/role/{role}")
    public List<UserEnity> getByRole(@PathVariable String role){
        return service.getByRole(role);
    }
    @GetMapping("/api/users/department/{id}")
    public List<UserEnity> getByDepartment(@PathVariable int id){
        return service.getByDepartment(id);
    }
    @GetMapping("/getById/{id}")
    public UserEnity getById(@PathVariable int id){
        return service.getById(id);
    }
    @DeleteMapping("/api/users/{id}")
    public String deleteById(@PathVariable int id){
        try {
            service.delectById(id);
            return "delectect";
        } catch (Exception e) {
            return "error ";
        }
    }
    
}
