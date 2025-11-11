package com.example.microservice.api1.service;

import com.example.microservice.api1.entity.Department;
import com.example.microservice.api1.repository.DepartmentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository repo;

    public DepartmentService(DepartmentRepository repo) {
        this.repo = repo;
    }

    public Department saveDepartment(Department department) {
        return repo.save(department);
    }

    public Department getDepartment(Long id) {
        return repo.findById(id).orElse(null);
    }
}
