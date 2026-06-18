package com.re.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth/login")
public class AuthController {
    @GetMapping
    public ResponseEntity<String> login(){
        return ResponseEntity.ok("API Public hoạt động!");
    }
}
