package com.example.CampusService.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.CampusService.Model.requestsEnity;
import com.example.CampusService.Service.requestsService;

@RestController
public class requestsController {
    private requestsService service;

    public requestsController(requestsService service){
        this.service = service;
    }
    @PostMapping("/api/requests")
    public requestsEnity insert(@RequestBody requestsEnity request){
        return service.insert(request);
    }
    @GetMapping("/api/requests")
    public List<requestsEnity> getAll(){
        return service.getAll();
    }
    @GetMapping("/api/requests/{id}")
    public requestsEnity getById(@PathVariable int id){
        return service.getById(id);
    }
    @PutMapping("/api/requests/{id}")
    public requestsEnity updateById(@PathVariable int id, @RequestBody requestsEnity request){
        return service.updateById(id, request);
    }
    @DeleteMapping("/api/requests/{id}")
    public void deleteById(@PathVariable int id){
        service.deleteById(id);
    }
    @GetMapping("/api/requests/user/{userId}")
    public List<requestsEnity> getByUser(@PathVariable int userId){
        return service.getByUser(userId);
    }
    @GetMapping("/api/requests/status/{status}")
    public List<requestsEnity> getByStatus(@PathVariable String status){
        return service.getByStatus(status);
    }
    @GetMapping("/api/requests/priority/{priority}")
    public List<requestsEnity> getByPriority(@PathVariable String priority){
        return service.getByPriority(priority);
    }
    @PutMapping("/api/requests/{id}/assign/{technicianId}")
    public requestsEnity assignTechnician(@PathVariable int id, @PathVariable int technicianId){
        return service.assignTechnician(id, technicianId);
    }
    @PutMapping("/api/requests/{id}/status/{status}")
    public requestsEnity updateStatus(@PathVariable int id, @PathVariable String status){
        return service.updateStatus(id, status);
    }
    @PutMapping("/api/requests/{id}/reopen")
    public requestsEnity reopenByAdmin(@PathVariable int id,
            @RequestParam boolean adminAuthorized){
        return service.reopenByAdmin(id, adminAuthorized);
    }
    
    
}