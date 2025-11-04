package com.ra.repositories;

import com.ra.models.entity.Building;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public interface BuildingRepository extends JpaRepository<Building,Integer> {
    Page<Building> getAllByBuildingNameContains(String buildingName, Pageable pageable);

    boolean existsBuildingsByBuildingName(String buildingName);
    boolean existsByBuildingNameAndIdNot(String buildingName, int id);

}
