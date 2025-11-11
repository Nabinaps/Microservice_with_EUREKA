package com.example.microservice.api2.controller;


import com.example.microservice.api2.dto.UserDepartmentResponse;
import com.example.microservice.api2.entity.User;
import com.example.microservice.api2.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping
    public User save(@RequestBody User user) {
        return service.saveUser(user);
    }

    @GetMapping("/{id}")
    public UserDepartmentResponse getUserWithDept(@PathVariable Long id) {
        return service.getUserWithDepartment(id);
    }
}
