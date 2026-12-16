package com.example.CampusService.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CampusService.Model.MaintenEnity;
import com.example.CampusService.Service.MaintenService;

@RestController
public class MaintenController {
    private MaintenService service;
    public MaintenController(MaintenService service){
        this.service=service;
    }
    @PostMapping("/api/maintenance-updates")
    public MaintenEnity insert(@RequestBody MaintenEnity update){
        return service.insert(update);
    }
    @GetMapping("/api/maintenance-updates")
    public List<MaintenEnity> getAll(){
        return service.getAll();
    }
    @GetMapping("/api/maintenance-updates/{id}")
    public MaintenEnity getById(@PathVariable int id){
        return service.getById(id);
    }
    @PutMapping("/api/maintenance-updates/{id}")
    public MaintenEnity updateById(@PathVariable int id, @RequestBody MaintenEnity update){
        return service.updateById(id, update);
    }
    @DeleteMapping("/api/maintenance-updates/{id}")
    public void deleteById(@PathVariable int id){
        service.deleteById(id);
    }
    @GetMapping("/api/maintenance-updates/request/{requestId}")
    public List<MaintenEnity> getByRequest(@PathVariable int requestId){
        return service.getByRequest(requestId);
    }
    
}
