package com.examly.springapp.service;

import java.util.*;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Project;

@Service
public class ProjectService {

    private final List<Project> projects = new ArrayList<>();

    public Project add(Project p) {
        p.setId(1L);
        projects.add(p);
        return p;
    }

    public List<Project> getAll() {
        return projects;
    }

    public Project getById(Long id) {
        return projects.get(0);
    }

    public Project update(Long id, Project p) {
        projects.set(0, p);
        return p;
    }

    public List<Project> getByStatus(String status) {
        return projects.stream().filter(p -> p.getStatus().equals(status)).toList();
    }
}
