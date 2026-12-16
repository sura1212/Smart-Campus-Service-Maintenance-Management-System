package com.example.CampusService.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.CampusService.Model.requestsEnity;
import com.example.CampusService.Reponsitory.requestsReponsitory;

@Component
public class requestsDAO {
    private requestsReponsitory reponsitory;
    public  requestsDAO(requestsReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public requestsEnity insert(requestsEnity request){
        return reponsitory.save(request);
    }
    public List<requestsEnity> getAll(){
        return reponsitory.findAll();
    }
    public requestsEnity getById(int id){
        return reponsitory.findById(id).orElseThrow();
    }
    public requestsEnity updateById(int id, requestsEnity request){
        requestsEnity existing = reponsitory.findById(id).orElseThrow();
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setPriority(request.getPriority());
        existing.setStatus(request.getStatus());
        existing.setUser_id(request.getUser_id());
        existing.setAsset_id(request.getAsset_id());
        existing.setTechnician_id(request.getTechnician_id());
        existing.setCreated_at(request.getCreated_at());
        existing.setResolved_at(request.getResolved_at());
        return reponsitory.save(existing);
    }
    public void deleteById(int id){
        reponsitory.deleteById(id);
    }
    public List<requestsEnity> getByUser(int user_id){
        return reponsitory.findByUserId(user_id);
    }
    public List<requestsEnity> getByStatus(String status){
        return reponsitory.findByStatus(status);
    }
    public List<requestsEnity> getByPriority(String priority){
        return reponsitory.findByPriority(priority);
    }
    public requestsEnity assignTechnician(int id, int technician_id){
        requestsEnity request = reponsitory.findById(id).orElseThrow();
        request.setTechnician_id(technician_id);
        return reponsitory.save(request);
    }
    public requestsEnity updateStatus(int id, String status){
        requestsEnity request = reponsitory.findById(id).orElseThrow();
        request.setStatus(status);
        return reponsitory.save(request);
    }
    
}
