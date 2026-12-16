package com.example.CampusService.DAO;
import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.CampusService.Model.DepartmentEnity;
import com.example.CampusService.Reponsitory.DepartmentResponsitory;
import com.example.CampusService.Reponsitory.assetsReponsitory;

@Component
public class DepartmentDAO {
    private DepartmentResponsitory responsitory;
    private assetsReponsitory assetsResponsitory;
    public DepartmentDAO(DepartmentResponsitory responsitory){
       this.responsitory=responsitory;
    }
    @Autowired
    public DepartmentDAO(DepartmentResponsitory responsitory, assetsReponsitory assetsResponsitory){
       this.responsitory=responsitory;
       this.assetsResponsitory=assetsResponsitory;
    }
    public DepartmentEnity insert(DepartmentEnity info){
        return responsitory.save(info);
    }
    public List<DepartmentEnity> getAll(){
        return responsitory.findAll();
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
        if (assetsResponsitory != null && assetsResponsitory.existsByDepartmentId(id)) {
            throw new IllegalStateException("Department cannot be deleted because it has existing assets");
        }
        responsitory.deleteById(id);
    }
    
}
