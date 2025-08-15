package com.alura.forohub.controller;

import com.alura.forohub.dto.LoginRequest;
import com.alura.forohub.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest request) {
        // Validación de usuario en un caso real
        return jwtUtil.generateToken(request.getEmail());
    }
}
