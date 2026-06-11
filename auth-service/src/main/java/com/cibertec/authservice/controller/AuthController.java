package com.cibertec.authservice.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cibertec.authservice.dto.AuthResponse;
import com.cibertec.authservice.dto.LoginRequest;
import com.cibertec.authservice.dto.RegisterRequest;
import com.cibertec.authservice.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

	private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public String registrar(@RequestBody RegisterRequest request) {
        return service.registrar(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {
        return service.login(request);
    }
}
