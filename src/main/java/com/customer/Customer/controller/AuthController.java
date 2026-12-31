package com.customer.Customer.controller;


import com.customer.Customer.config.AuthService;
import com.customer.Customer.dtos.LoginRequest;
import com.customer.Customer.dtos.RegisterRequest;

import com.customer.Customer.response.LoginResponse;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    private final AuthService authService;

    public AuthController( AuthService authService){
        this.authService = authService;

    }

    @PostMapping("/register")
    public String register(@RequestBody RegisterRequest registerRequest){
        return authService.register(registerRequest);
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest loginRequest){
        return authService.login(loginRequest);
    }
}
