package com.example.microservice.api1.repository;

import com.example.microservice.api1.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {}
