package com.example.CampusService.DAO;

import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.CampusService.Model.requestsEnity;
import com.example.CampusService.Reponsitory.requestsReponsitory;
import com.example.CampusService.Reponsitory.assetsReponsitory;
import com.example.CampusService.Reponsitory.UserReponsitory;
import com.example.CampusService.Model.assetsEnity;
import com.example.CampusService.Model.UserEnity;

@Component
public class requestsDAO {
    private requestsReponsitory reponsitory;
    private assetsReponsitory assetsResponsitory;
    private UserReponsitory userResponsitory;
    public  requestsDAO(requestsReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    @Autowired
    public requestsDAO(requestsReponsitory reponsitory, assetsReponsitory assetsResponsitory,
                        UserReponsitory userResponsitory){
        this.reponsitory=reponsitory;
        this.assetsResponsitory=assetsResponsitory;
        this.userResponsitory=userResponsitory;
    }
    public requestsEnity insert(requestsEnity request){
        validateAsset(request.getAsset_id());
        request.setRequest_id(0);
        if (request.getStatus() == null || request.getStatus().isBlank()) {
            request.setStatus("OPEN");
        }
        if (!"OPEN".equalsIgnoreCase(request.getStatus())) {
            throw new IllegalArgumentException("A new request must start in OPEN status");
        }
        if (request.getCreated_at() == null) {
            request.setCreated_at(LocalDate.now());
        }
        return reponsitory.save(request);
    }
    public List<requestsEnity> getAll(){
        return reponsitory.findAll();
    }
    public requestsEnity getById(int id){
        return reponsitory.findById(id).orElseThrow();
    }
    public requestsEnity updateById(int id, requestsEnity request){
        requestsEnity existing = reponsitory.findById(id).orElseThrow();
        validateStatusTransition(existing.getStatus(), request.getStatus());
        if (request.getResolved_at() == null) {
            request.setResolved_at(existing.getResolved_at());
        }
        validateResolvedDate(request);
        validateAsset(request.getAsset_id());
        existing.setTitle(request.getTitle());
        existing.setDescription(request.getDescription());
        existing.setPriority(request.getPriority());
        existing.setStatus(request.getStatus());
        existing.setUser_id(request.getUser_id());
        existing.setAsset_id(request.getAsset_id());
        existing.setTechnician_id(request.getTechnician_id());
        existing.setCreated_at(request.getCreated_at());
        existing.setResolved_at(request.getResolved_at());
        return reponsitory.save(existing);
    }
    public void deleteById(int id){
        reponsitory.deleteById(id);
    }
    public List<requestsEnity> getByUser(int user_id){
        return reponsitory.findByUserId(user_id);
    }
    public List<requestsEnity> getByStatus(String status){
        return reponsitory.findByStatus(status);
    }
    public List<requestsEnity> getByPriority(String priority){
        return reponsitory.findByPriority(priority);
    }
    public requestsEnity assignTechnician(int id, int technician_id){
        requestsEnity request = reponsitory.findById(id).orElseThrow();
        if (userResponsitory == null) {
            throw new IllegalStateException("User repository is not configured");
        }
        UserEnity technician = userResponsitory.findById(technician_id).orElseThrow(
            () -> new IllegalArgumentException("Technician not found"));
        if (!"TECHNICIAN".equalsIgnoreCase(technician.getRole())) {
            throw new IllegalArgumentException("Assigned user must have the TECHNICIAN role");
        }
        validateStatusTransition(request.getStatus(), "ASSIGNED");
        request.setTechnician_id(technician_id);
        request.setStatus("ASSIGNED");
        return reponsitory.save(request);
    }
    public requestsEnity updateStatus(int id, String status){
        requestsEnity request = reponsitory.findById(id).orElseThrow();
        validateStatusTransition(request.getStatus(), status);
        if ("RESOLVED".equalsIgnoreCase(status)) {
            request.setResolved_at(LocalDate.now());
        } else if ("CLOSED".equalsIgnoreCase(status) && request.getResolved_at() == null) {
            throw new IllegalArgumentException("A resolved request must have a resolution date");
        }
        request.setStatus(status.toUpperCase());
        return reponsitory.save(request);
    }
    public requestsEnity reopenByAdmin(int id, boolean adminAuthorized){
        requestsEnity request = reponsitory.findById(id).orElseThrow();
        if (!"CLOSED".equalsIgnoreCase(request.getStatus())) {
            throw new IllegalStateException("Only completed (CLOSED) requests can be reopened");
        }
        if (!adminAuthorized) {
            throw new SecurityException("Admin authorization is required to reopen a completed request");
        }
        request.setStatus("OPEN");
        request.setResolved_at(null);
        request.setTechnician_id(0);
        return reponsitory.save(request);
    }
    private void validateAsset(int assetId){
        if (assetsResponsitory == null) {
            throw new IllegalStateException("Asset repository is not configured");
        }
        assetsEnity asset = assetsResponsitory.findById(assetId).orElseThrow(
            () -> new IllegalArgumentException("A valid asset must be selected"));
        if (!"ACTIVE".equalsIgnoreCase(asset.getAsset_status())) {
            throw new IllegalStateException("Only active assets can receive new service requests");
        }
    }
    private void validateResolvedDate(requestsEnity request){
        if ("RESOLVED".equalsIgnoreCase(request.getStatus()) && request.getResolved_at() == null) {
            throw new IllegalArgumentException("A resolved request must have a resolution date");
        }
        if ("CLOSED".equalsIgnoreCase(request.getStatus()) && request.getResolved_at() == null) {
            throw new IllegalArgumentException("A resolved request must have a resolution date");
        }
    }
    private void validateStatusTransition(String current, String next){
        if (next == null || next.isBlank()) {
            throw new IllegalArgumentException("Status is required");
        }
        String from = current == null ? "OPEN" : current.toUpperCase();
        String to = next.toUpperCase();
        if (from.equals(to)) {
            return;
        }
        boolean valid = ("OPEN".equals(from) && "ASSIGNED".equals(to))
            || ("ASSIGNED".equals(from) && "IN_PROGRESS".equals(to))
            || ("IN_PROGRESS".equals(from) && "RESOLVED".equals(to))
            || ("RESOLVED".equals(from) && "CLOSED".equals(to));
        if (!valid) {
            throw new IllegalStateException("Invalid status transition: " + from + " -> " + to);
        }
    }
    
}
