package com.example.CampusService.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class assetsEnity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int assets_id;
    private String assets_name;
    private String asset_code;
    private String asset_type;
    private  String location;
    private LocalDate date;
    private String  asset_status;
    private int department_id;
    public int getAssets_id() {
        return assets_id;
    }
    public void setAssets_id(int assets_id) {
        this.assets_id = assets_id;
    }
    public String getAssets_name() {
        return assets_name;
    }
    public void setAssets_name(String assets_name) {
        this.assets_name = assets_name;
    }
    public String getAsset_code() {
        return asset_code;
    }
    public void setAsset_code(String asset_code) {
        this.asset_code = asset_code;
    }
    public String getAsset_type() {
        return asset_type;
    }
    public void setAsset_type(String asset_type) {
        this.asset_type = asset_type;
    }
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        this.location = location;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
    public String getAsset_status() {
        return asset_status;
    }
    public void setAsset_status(String asset_status) {
        this.asset_status = asset_status;
    }
    public int getDepartment_id() {
        return department_id;
    }
    public void setDepartment_id(int department_id) {
        this.department_id = department_id;
    }
    
}
