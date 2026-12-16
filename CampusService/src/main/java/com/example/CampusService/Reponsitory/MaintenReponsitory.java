package com.example.CampusService.Reponsitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CampusService.Model.MaintenEnity;

public interface MaintenReponsitory extends  JpaRepository<MaintenEnity,Integer>{

    @Query("SELECT m FROM MaintenEnity m WHERE m.request_id = :request_id")
    List<MaintenEnity> findByRequestId(@Param("request_id") int request_id);
}
