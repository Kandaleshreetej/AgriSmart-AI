package com.agrismartai.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.agrismartai.dto.AuthResponse;
import com.agrismartai.dto.LoginRequest;
import com.agrismartai.dto.RegisterRequest;
import com.agrismartai.model.User;
import com.agrismartai.security.JwtService;
import com.agrismartai.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtService jwtService;

    @PostMapping("/register")
    public AuthResponse register(@RequestBody RegisterRequest request) {

        User user = new User();

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());
        user.setAddress(request.getAddress());

        User savedUser = userService.registerUser(user);

        if (savedUser == null) {
            return new AuthResponse(false, "Email already exists", null);
        }

        return new AuthResponse(true, "User Registered Successfully", null);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody LoginRequest request) {

        User user = userService.loginUser(
                request.getEmail(),
                request.getPassword());

        if (user == null) {
            return new AuthResponse(
                    false,
                    "Invalid Email or Password",
                    null
            );
        }

        String token = jwtService.generateToken(user.getEmail());

        return new AuthResponse(
                true,
                "Login Successful",
                token
        );
    }
}