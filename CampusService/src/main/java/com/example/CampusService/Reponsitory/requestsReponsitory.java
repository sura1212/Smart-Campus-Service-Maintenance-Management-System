package com.example.CampusService.Reponsitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CampusService.Model.requestsEnity;

public interface requestsReponsitory extends JpaRepository<requestsEnity,Integer> {

    @Query("SELECT r FROM requestsEnity r WHERE r.user_id = :user_id")
    List<requestsEnity> findByUserId(@Param("user_id") int user_id);

    @Query("SELECT r FROM requestsEnity r WHERE r.status = :status")
    List<requestsEnity> findByStatus(@Param("status") String status);

    @Query("SELECT r FROM requestsEnity r WHERE r.priority = :priority")
    List<requestsEnity> findByPriority(@Param("priority") String priority);
}
