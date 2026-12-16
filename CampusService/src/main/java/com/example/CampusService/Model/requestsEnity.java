package com.example.CampusService.Model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class requestsEnity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int request_id;
    private String title;
    private  String description;
    private String priority;
    private String status;
    private int user_id;
    private int asset_id;
    private int technician_id;
    private LocalDate created_at;
    public int getRequest_id() {
        return request_id;
    }
    public void setRequest_id(int request_id) {
        this.request_id = request_id;
    }
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }
    public String getPriority() {
        return priority;
    }
    public void setPriority(String priority) {
        this.priority = priority;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
    public int getUser_id() {
        return user_id;
    }
    public void setUser_id(int user_id) {
        this.user_id = user_id;
    }
    public int getAsset_id() {
        return asset_id;
    }
    public void setAsset_id(int asset_id) {
        this.asset_id = asset_id;
    }
    public int getTechnician_id() {
        return technician_id;
    }
    public void setTechnician_id(int technician_id) {
        this.technician_id = technician_id;
    }
    public LocalDate getCreated_at() {
        return created_at;
    }
    public void setCreated_at(LocalDate created_at) {
        this.created_at = created_at;
    }
    public LocalDate getResolved_at() {
        return resolved_at;
    }
    public void setResolved_at(LocalDate resolved_at) {
        this.resolved_at = resolved_at;
    }
    private LocalDate resolved_at;
    
    
}
