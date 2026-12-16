package com.example.CampusService.Reponsitory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.CampusService.Model.assetsEnity;

public interface assetsReponsitory extends JpaRepository<assetsEnity,Integer>{
    @Query("SELECT COUNT(a) > 0 FROM assetsEnity a WHERE a.department_id = :department_id")
    boolean existsByDepartmentId(@Param("department_id") int department_id);

    @Query("SELECT a FROM assetsEnity a WHERE a.department_id = :department_id")
    List<assetsEnity> findByDepartmentId(@Param("department_id") int department_id);

    @Query("SELECT a FROM assetsEnity a WHERE a.asset_type = :asset_type")
    List<assetsEnity> findByAssetType(@Param("asset_type") String asset_type);

    @Query("SELECT a FROM assetsEnity a WHERE a.asset_status = :asset_status")
    List<assetsEnity> findByAssetStatus(@Param("asset_status") String asset_status);
}
