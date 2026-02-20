
package com.zeotap.incidenttracker.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.zeotap.incidenttracker.entity.Incident;
import com.zeotap.incidenttracker.repository.IncidentRepository;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin

public class IncidentController {

    @Autowired
    private IncidentRepository repo;

    // POST API
    @PostMapping
    public Incident create(@RequestBody Incident incident) {

        return repo.save(incident);

    }

    // GET ALL API
    @GetMapping
    public List<Incident> getAll() {

        return repo.findAll();
    }
    // GET BY ID API
    @GetMapping("/{id}")
    public Incident getById(@PathVariable Long id) {

        return repo.findById(id).orElse(null);
    }
}