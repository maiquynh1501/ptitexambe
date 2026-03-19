package com.ptit.exam.exam_system.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    String username;
    String email;
    String password;
    String fullName;
}