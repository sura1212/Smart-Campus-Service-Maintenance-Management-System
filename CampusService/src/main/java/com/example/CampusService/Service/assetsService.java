package com.example.CampusService.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.CampusService.DAO.assetsDAO;
import com.example.CampusService.Model.assetsEnity;
@Service
public class assetsService {
    private  assetsDAO dao;
    public  assetsService(assetsDAO dao){
        this.dao=dao;
    }
    public assetsEnity insert(assetsEnity asset){
        return dao.insert(asset);
    }
    public List<assetsEnity> getAll(){
        return dao.getAll();
    }
    public assetsEnity getById(int id){
        return dao.getById(id);
    }
    public assetsEnity updateById(int id, assetsEnity asset){
        return dao.updateById(id, asset);
    }
    public void deleteById(int id){
        dao.deleteById(id);
    }
    public List<assetsEnity> getByDepartment(int department_id){
        return dao.getByDepartment(department_id);
    }
    public List<assetsEnity> getByType(String asset_type){
        return dao.getByType(asset_type);
    }
    public List<assetsEnity> getByStatus(String asset_status){
        return dao.getByStatus(asset_status);
    }
    
}
