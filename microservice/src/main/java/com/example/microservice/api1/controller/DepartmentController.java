package com.example.microservice.api1.controller;

import com.example.microservice.api1.entity.Department;
import com.example.microservice.api1.service.DepartmentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/departments")
public class DepartmentController {

    private final DepartmentService service;

    public DepartmentController(DepartmentService service) {
        this.service = service;
    }

    @PostMapping
    public Department save(@RequestBody Department department) {
        return service.saveDepartment(department);
    }

    @GetMapping("/{id}")
    public Department findById(@PathVariable Long id) {
        return service.getDepartment(id);
    }
}
