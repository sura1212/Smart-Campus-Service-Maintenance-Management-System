package com.example.CampusService.DAO;
import java.util.*;

import org.springframework.stereotype.Component;

import com.example.CampusService.Model.DepartmentEnity;
import com.example.CampusService.Reponsitory.DepartmentResponsitory;

@Component
public class DepartmentDAO {
    private DepartmentResponsitory responsitory;
    public DepartmentDAO(DepartmentResponsitory responsitory){
       this.responsitory=responsitory;
    }
    public DepartmentEnity insert(DepartmentEnity info){
        return responsitory.save(info);
    }
    public List<DepartmentEnity> getByDepartment(String dep){
        return responsitory.findByDepartmentName(dep);

    }
    public  DepartmentEnity getById(int id){
        return responsitory.findById(id).get();
    }
    public  DepartmentEnity updateById(int id,DepartmentEnity info){
        DepartmentEnity olddate=responsitory.findById(id).orElseThrow();
        olddate.setDepartment_name(info.getDepartment_name());
        olddate.setBuilding(info.getBuilding());
        olddate.setFloor(info.getFloor());
        return responsitory.save(olddate);
    }
    public void delect(int id){
        responsitory.deleteById(id);
    }
    
}
