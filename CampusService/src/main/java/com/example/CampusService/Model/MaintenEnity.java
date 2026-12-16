package com.example.CampusService.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class MaintenEnity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int update_id;
    private int request_id;
    private  int tevhnician_id;
    private String update_description;
    private  String updated_status;
    private LocalDate updated_at;
    public int getUpdate_id() {
        return update_id;
    }
    public void setUpdate_id(int update_id) {
        this.update_id = update_id;
    }
    public int getRequest_id() {
        return request_id;
    }
    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }
    public int getTevhnician_id() {
        return tevhnician_id;
    }
    public void setTevhnician_id(int tevhnician_id) {
        this.tevhnician_id = tevhnician_id;
    }
    public int getTechnician_id() {
        return tevhnician_id;
    }
    public void setTechnician_id(int technician_id) {
        this.tevhnician_id = technician_id;
    }
    public String getUpdate_description() {
        return update_description;
    }
    public void setUpdate_description(String update_description) {
        this.update_description = update_description;
    }
    public String getUpdated_status() {
        return updated_status;
    }
    public void setUpdated_status(String updated_status) {
        this.updated_status = updated_status;
    }
    public LocalDate getUpdated_at() {
        return updated_at;
    }
    public void setUpdated_at(LocalDate updated_at) {
        this.updated_at = updated_at;
    }
    
    
}
