package com.product.controller;

import com.product.Security.JwtUtil;
import com.product.dto.AuthRequest;
import com.product.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return authService.register(
                request.getUsername(),
                request.getPassword()
        );
    }

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request) {
        return authService.login(
                request.getUsername(),
                request.getPassword()
        );
    }

}
