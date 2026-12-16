package com.example.CampusService.DAO;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.CampusService.Model.assetsEnity;
import com.example.CampusService.Reponsitory.assetsReponsitory;
@Component
public class assetsDAO {
    private assetsReponsitory reponsitory;
    public assetsDAO(assetsReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    public assetsEnity insert(assetsEnity asset){
        return reponsitory.save(asset);
    }
    public List<assetsEnity> getAll(){
        return reponsitory.findAll();
    }
    public assetsEnity getById(int id){
        return reponsitory.findById(id).orElseThrow();
    }
    public assetsEnity updateById(int id, assetsEnity asset){
        assetsEnity existing = reponsitory.findById(id).orElseThrow();
        existing.setAssets_name(asset.getAssets_name());
        existing.setAsset_code(asset.getAsset_code());
        existing.setAsset_type(asset.getAsset_type());
        existing.setLocation(asset.getLocation());
        existing.setDate(asset.getDate());
        existing.setAsset_status(asset.getAsset_status());
        existing.setDepartment_id(asset.getDepartment_id());
        return reponsitory.save(existing);
    }
    public void deleteById(int id){
        reponsitory.deleteById(id);
    }
    public List<assetsEnity> getByDepartment(int department_id){
        return reponsitory.findByDepartmentId(department_id);
    }
    public List<assetsEnity> getByType(String asset_type){
        return reponsitory.findByAssetType(asset_type);
    }
    public List<assetsEnity> getByStatus(String asset_status){
        return reponsitory.findByAssetStatus(asset_status);
    }
    
}
