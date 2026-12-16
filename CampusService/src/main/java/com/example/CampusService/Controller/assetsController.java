package com.example.CampusService.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.CampusService.Model.assetsEnity;
import com.example.CampusService.Service.assetsService;

@RestController
public class assetsController {
    private assetsService service;
    public assetsController(assetsService service){
        this.service=service;
    }
    @PostMapping("/api/assets")
    public assetsEnity insert(@RequestBody assetsEnity asset){
        return service.insert(asset);
    }
    @GetMapping("/api/assets")
    public List<assetsEnity> getAll(){
        return service.getAll();
    }
    @GetMapping("/api/assets/{id}")
    public assetsEnity getById(@PathVariable int id){
        return service.getById(id);
    }
    @PutMapping("/api/assets/{id}")
    public assetsEnity updateById(@PathVariable int id, @RequestBody assetsEnity asset){
        return service.updateById(id, asset);
    }
    @DeleteMapping("/api/assets/{id}")
    public void deleteById(@PathVariable int id){
        service.deleteById(id);
    }
    @GetMapping("/api/assets/department/{id}")
    public List<assetsEnity> getByDepartment(@PathVariable int id){
        return service.getByDepartment(id);
    }
    @GetMapping("/api/assets/type/{type}")
    public List<assetsEnity> getByType(@PathVariable String type){
        return service.getByType(type);
    }
    @GetMapping("/api/assets/status/{status}")
    public List<assetsEnity> getByStatus(@PathVariable String status){
        return service.getByStatus(status);
    }
    
}
