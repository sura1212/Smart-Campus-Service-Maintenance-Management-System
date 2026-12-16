package com.example.CampusService.DAO;

import java.util.List;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.example.CampusService.Model.MaintenEnity;
import com.example.CampusService.Reponsitory.MaintenReponsitory;
import com.example.CampusService.Reponsitory.requestsReponsitory;
import com.example.CampusService.Model.requestsEnity;

@Component
public class MaintenDAO {
    private MaintenReponsitory reponsitory;
    private requestsReponsitory requestsResponsitory;
    public MaintenDAO(MaintenReponsitory reponsitory){
        this.reponsitory=reponsitory;
    }
    @Autowired
    public MaintenDAO(MaintenReponsitory reponsitory, requestsReponsitory requestsResponsitory){
        this.reponsitory=reponsitory;
        this.requestsResponsitory=requestsResponsitory;
    }
    @Transactional
    public MaintenEnity insert(MaintenEnity update){
        if (requestsResponsitory == null) {
            throw new IllegalStateException("Request repository is not configured");
        }
        requestsEnity request = requestsResponsitory.findById(update.getRequest_id()).orElseThrow(
            () -> new IllegalArgumentException("Maintenance update must reference a valid request"));
        if (request.getTechnician_id() <= 0
                || request.getTechnician_id() != update.getTevhnician_id()) {
            throw new SecurityException("A technician can update only requests assigned to them");
        }
        String nextStatus = update.getUpdated_status();
        if (nextStatus != null && !nextStatus.isBlank()) {
            String currentStatus = request.getStatus() == null
                ? "OPEN" : request.getStatus().toUpperCase();
            nextStatus = nextStatus.toUpperCase();
            boolean validTransition = ("ASSIGNED".equals(currentStatus)
                    && "IN_PROGRESS".equals(nextStatus))
                || ("IN_PROGRESS".equals(currentStatus) && "RESOLVED".equals(nextStatus))
                || ("RESOLVED".equals(currentStatus) && "CLOSED".equals(nextStatus));
            if (!validTransition) {
                throw new IllegalStateException(
                    "Invalid status transition: " + currentStatus + " -> " + nextStatus);
            }
            if ("RESOLVED".equals(nextStatus)) {
                request.setResolved_at(LocalDate.now());
            }
            if ("CLOSED".equals(nextStatus) && request.getResolved_at() == null) {
                throw new IllegalStateException("A resolved request must have a resolution date");
            }
            request.setStatus(nextStatus);
            requestsResponsitory.save(request);
            update.setUpdated_status(nextStatus);
        }
        update.setUpdate_id(0);
        update.setUpdated_at(LocalDate.now());
        return reponsitory.save(update);
    }
    public List<MaintenEnity> getAll(){
        return reponsitory.findAll();
    }
    public MaintenEnity getById(int id){
        return reponsitory.findById(id).orElseThrow();
    }
    public MaintenEnity updateById(int id, MaintenEnity update){
        MaintenEnity existing = reponsitory.findById(id).orElseThrow();
        requestsEnity request = requestsResponsitory.findById(update.getRequest_id()).orElseThrow(
            () -> new IllegalArgumentException("Maintenance update must reference a valid request"));
        if (request.getTechnician_id() != update.getTevhnician_id()) {
            throw new SecurityException("A technician can update only requests assigned to them");
        }
        existing.setRequest_id(update.getRequest_id());
        existing.setTevhnician_id(update.getTevhnician_id());
        existing.setUpdate_description(update.getUpdate_description());
        existing.setUpdated_status(update.getUpdated_status());
        existing.setUpdated_at(update.getUpdated_at());
        return reponsitory.save(existing);
    }
    public void deleteById(int id){
        reponsitory.deleteById(id);
    }
    public List<MaintenEnity> getByRequest(int request_id){
        return reponsitory.findByRequestId(request_id);
    }
}
