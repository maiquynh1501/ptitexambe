package com.ptit.exam.exam_system.service;

import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.*;

import com.ptit.exam.exam_system.entity.User;
import com.ptit.exam.exam_system.dto.*;

@Service
public class AuthService {

    private List<User> users = new ArrayList<>();

    // ================= REGISTER =================
    public User register(RegisterRequest r){

        // validate
        if (r.getUsername() == null || r.getUsername().trim().isEmpty()) {
            throw new RuntimeException("Username không được để trống");
        }

        if (r.getPassword() == null || r.getPassword().trim().isEmpty()) {
            throw new RuntimeException("Password không được để trống");
        }

        // check trùng username (ANTI NULL)
        boolean exists = users.stream()
                .anyMatch(u -> Objects.equals(u.getUsername(), r.getUsername()));

        if (exists) {
            throw new RuntimeException("Username đã tồn tại");
        }

        // tạo user
        User u = new User(
                UUID.randomUUID().toString(),
                r.getUsername(),
                r.getEmail(),
                r.getPassword(),
                r.getFullName(),
                "STUDENT"
        );

        users.add(u);

        return u;
    }

    // ================= LOGIN =================
    public Map<String,Object> login(LoginRequest r){

        if (r.getUsername() == null || r.getPassword() == null) {
            throw new RuntimeException("Thiếu username hoặc password");
        }

        User u = users.stream()
                .filter(x ->
                        Objects.equals(x.getUsername(), r.getUsername()) &&
                                Objects.equals(x.getPassword(), r.getPassword())
                )
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Sai tài khoản hoặc mật khẩu"));

        return Map.of(
                "accessToken","fake-token",
                "user",u
        );
    }

    // ================= CURRENT USER =================
    public User getCurrentUser(){
        return users.isEmpty() ? null : users.get(0);
    }
}