package com.example.CampusService.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CampusService.DAO.MaintenDAO;
import com.example.CampusService.Model.MaintenEnity;

@Service
public class MaintenService {
    private MaintenDAO dao;
    public  MaintenService(MaintenDAO dao){
        this.dao=dao;
    }
    public MaintenEnity insert(MaintenEnity update){
        return dao.insert(update);
    }
    public List<MaintenEnity> getAll(){
        return dao.getAll();
    }
    public MaintenEnity getById(int id){
        return dao.getById(id);
    }
    public MaintenEnity updateById(int id, MaintenEnity update){
        return dao.updateById(id, update);
    }
    public void deleteById(int id){
        dao.deleteById(id);
    }
    public List<MaintenEnity> getByRequest(int request_id){
        return dao.getByRequest(request_id);
    }
    
}
