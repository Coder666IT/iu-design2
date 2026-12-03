package com.example.likeherotozero.repository;

import com.example.likeherotozero.model.EmissionRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EmissionRepository extends JpaRepository<EmissionRecord, Long> {

    Optional<EmissionRecord> findFirstByCountryNameOrderByYearDesc(String countryName);

    @Query("SELECT DISTINCT e.countryName FROM EmissionRecord e ORDER BY e.countryName ASC")
    List<String> findAllDistinctCountries();

    List<EmissionRecord> findAllByOrderByCountryNameAscYearDesc();
}