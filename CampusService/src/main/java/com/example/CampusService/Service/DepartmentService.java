package com.example.CampusService.Service;
import  java.util.*;
import org.springframework.stereotype.Service;

import com.example.CampusService.DAO.DepartmentDAO;
import com.example.CampusService.Model.DepartmentEnity;

@Service
public class DepartmentService {
    private DepartmentDAO dao;
    public DepartmentService(DepartmentDAO dao){
        this.dao=dao;
    }
    public  DepartmentEnity insert(DepartmentEnity info){
        return dao.insert(info);
    }
    public List<DepartmentEnity> getAll(){
        return dao.getAll();
    }
    public List<DepartmentEnity> getByDepartment(String dep){
        return dao.getByDepartment(dep);

    }
    public DepartmentEnity getById(int id){
        return dao.getById(id);
    }
    public  DepartmentEnity updateById(int id,DepartmentEnity info){
        return  dao.updateById(id, info);
    }
    public  void deleteById(int id){
        dao.delect(id);
    }
    
}
