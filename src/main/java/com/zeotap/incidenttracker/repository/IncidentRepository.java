package com.zeotap.incidenttracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.zeotap.incidenttracker.entity.Incident;

public interface IncidentRepository extends JpaRepository<Incident, Long> {

}