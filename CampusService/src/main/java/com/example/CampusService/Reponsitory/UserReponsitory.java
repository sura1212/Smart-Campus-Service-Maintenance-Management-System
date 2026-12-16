package com.example.CampusService.Reponsitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CampusService.Model.UserEnity;

public interface UserReponsitory extends JpaRepository<UserEnity, Integer> {
    List<UserEnity> findByRole(String role);

    @Query("SELECT u FROM UserEnity u WHERE u.department_id = :department_id")
    List<UserEnity> findByDepartmentId(@Param("department_id") int department_id);
}
