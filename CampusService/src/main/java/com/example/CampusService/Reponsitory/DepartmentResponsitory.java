package com.example.CampusService.Reponsitory;
import java.util.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CampusService.Model.DepartmentEnity;

public interface DepartmentResponsitory extends JpaRepository<DepartmentEnity,Integer>{

    @Query("SELECT d FROM DepartmentEnity d WHERE d.department_name = :dep")
    List<DepartmentEnity> findByDepartmentName(@Param("dep") String dep);
}
