package com.example.CampusService.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.CampusService.Model.MaintenEnity;
import com.example.CampusService.Reponsitory.MaintenReponsitory;

@Component
public class MaintenDAO {
    private MaintenReponsitory reponsitory;
    public MaintenDAO(MaintenReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public MaintenEnity insert(MaintenEnity update){
        return reponsitory.save(update);
    }
    public List<MaintenEnity> getAll(){
        return reponsitory.findAll();
    }
    public MaintenEnity getById(int id){
        return reponsitory.findById(id).orElseThrow();
    }
    public MaintenEnity updateById(int id, MaintenEnity update){
        MaintenEnity existing = reponsitory.findById(id).orElseThrow();
        existing.setRequest_id(update.getRequest_id());
        existing.setTevhnician_id(update.getTevhnician_id());
        existing.setUpdate_description(update.getUpdate_description());
        existing.setUpdated_status(update.getUpdated_status());
        existing.setUpdated_at(update.getUpdated_at());
        return reponsitory.save(existing);
    }
    public void deleteById(int id){
        reponsitory.deleteById(id);
    }
    public List<MaintenEnity> getByRequest(int request_id){
        return reponsitory.findByRequestId(request_id);
    }
}
