package com.example.microservice.api2.dto;

import com.example.microservice.api2.entity.User;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// This DTO combines user info and department info into one response.
//@Data
//@NoArgsConstructor
//@AllArgsConstructor
public class UserDepartmentResponse {

    private Long userId;
    private String userName;
    private String email;

    private Long departmentId;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }

    public String getDepartmentName() {
        return departmentName;
    }

    public void setDepartmentName(String departmentName) {
        this.departmentName = departmentName;
    }

    public String getDepartmentCode() {
        return departmentCode;
    }

    public void setDepartmentCode(String departmentCode) {
        this.departmentCode = departmentCode;
    }

    private String departmentName;
    private String departmentCode;

    // ✅ Custom constructor to build directly from User + Department
    public UserDepartmentResponse(User user, Department department) {
        this.userId = user.getId();
        this.userName = user.getName();
        this.email = user.getEmail();
        this.departmentId = department.getId();
        this.departmentName = department.getName();
        this.departmentCode = department.getCode();
    }
}

