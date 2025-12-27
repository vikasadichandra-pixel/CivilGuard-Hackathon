package com.example.demo.controller;

import com.example.demo.entity.Incident;
import com.example.demo.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incidents")
@CrossOrigin(origins = "*")
public class IncidentController {

    @Autowired
    private IncidentRepository repository;

    // 1. Get all incidents
    @GetMapping
    public List<Incident> getAllIncidents() {
        return repository.findAll();
    }

    // 2. Report a new incident
    @PostMapping
    public Incident reportIncident(@RequestBody Incident incident) {
        return repository.save(incident);
    }

    // 3. Upvote/Verify an incident
    @PostMapping("/{id}/upvote")
    public Incident upvoteIncident(@PathVariable Long id) {
        return repository.findById(id).map(incident -> {
            incident.addUpvote();
            return repository.save(incident);
        }).orElseThrow(() -> new RuntimeException("Incident not found"));
    }
}