package com.ptit.exam.exam_system.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

import com.ptit.exam.exam_system.service.AuthService;
import com.ptit.exam.exam_system.dto.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired AuthService service;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest r){
        return ResponseEntity.ok(Map.of(
                "success", true,
                "data", service.register(r)
        ));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest r){
        return ResponseEntity.ok(Map.of(
                "success", true,
                "data", service.login(r)
        ));
    }
}