package com.example.microservice.api2.service;

import com.example.microservice.api2.dto.Department;
import com.example.microservice.api2.dto.UserDepartmentResponse;
import com.example.microservice.api2.entity.User;
import com.example.microservice.api2.repository.UserRepository;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserService {

    private final UserRepository repo;
    private final RestTemplate restTemplate;

    public UserService(UserRepository repo, RestTemplate restTemplate) {
        this.repo = repo;
        this.restTemplate = restTemplate;
    }

    public User saveUser(User user) {
        return repo.save(user);
    }

    public UserDepartmentResponse getUserWithDepartment(Long id) {
        User user = repo.findById(id).orElse(null);

        Department department = restTemplate.getForObject(
                "http://DEPARTMENT-SERVICE/departments/" + user.getDepartmentId(),
                Department.class);

        return new UserDepartmentResponse(user, department);
    }


}
