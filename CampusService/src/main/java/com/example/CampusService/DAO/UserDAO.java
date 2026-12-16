package com.example.CampusService.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.CampusService.Model.UserEnity;
import com.example.CampusService.Reponsitory.UserReponsitory;
@Component
public class UserDAO {
    private UserReponsitory reponsitory;
    public UserDAO(UserReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public UserEnity Insert(UserEnity date){
        return  reponsitory.save(date);
    }
    public  List<UserEnity> getAll(){
        return reponsitory.findAll();
    }
    public List<UserEnity> getByRole(String role){
        return reponsitory.findByRole(role);
    }
    public List<UserEnity> getByDepartment(int department_id){
        return reponsitory.findByDepartmentId(department_id);
    }
    public UserEnity getById(int id){
        return reponsitory.findById(id).get();
    }
    public  void delectById(int id){
        reponsitory.deleteById(id);
    }
    
}
