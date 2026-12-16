package com.example.CampusService.Service;
import java.util.*;

import org.springframework.stereotype.Service;

import com.example.CampusService.DAO.UserDAO;
import com.example.CampusService.Model.UserEnity;

@Service
public class UserService {
    private UserDAO dao;
    public UserService(UserDAO dao){
        this.dao=dao;
    }
    public UserEnity Insert(UserEnity date){
        return dao.Insert(date);
    }
    public  List<UserEnity> getAll(){
        return  dao.getAll();

    }
    public List<UserEnity> getByRole(String role){
        return dao.getByRole(role);
    }
    public List<UserEnity> getByDepartment(int department_id){
        return dao.getByDepartment(department_id);
    }
    public  UserEnity getById(int id){
        return  dao.getById(id);
    }
    public  void delectById(int id){
        dao.delectById(id);
    }

    
}
