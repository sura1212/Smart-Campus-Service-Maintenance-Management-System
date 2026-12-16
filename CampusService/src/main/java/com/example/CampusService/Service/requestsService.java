package com.example.CampusService.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CampusService.DAO.requestsDAO;
import com.example.CampusService.Model.requestsEnity;

@Service
public class requestsService {
    private requestsDAO dao;

    public requestsService(requestsDAO dao){
        this.dao = dao;
    }
    public requestsEnity insert(requestsEnity request){
        return dao.insert(request);
    }
    public List<requestsEnity> getAll(){
        return dao.getAll();
    }
    public requestsEnity getById(int id){
        return dao.getById(id);
    }
    public requestsEnity updateById(int id, requestsEnity request){
        return dao.updateById(id, request);
    }
    public void deleteById(int id){
        dao.deleteById(id);
    }
    public List<requestsEnity> getByUser(int user_id){
        return dao.getByUser(user_id);
    }
    public List<requestsEnity> getByStatus(String status){
        return dao.getByStatus(status);
    }
    public List<requestsEnity> getByPriority(String priority){
        return dao.getByPriority(priority);
    }
    public requestsEnity assignTechnician(int id, int technician_id){
        return dao.assignTechnician(id, technician_id);
    }
    public requestsEnity updateStatus(int id, String status){
        return dao.updateStatus(id, status);
    }
    public requestsEnity reopenByAdmin(int id, boolean adminAuthorized){
        return dao.reopenByAdmin(id, adminAuthorized);
    }
}
