package com.example.bookstrore.controller;

import com.example.bookstrore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/forgot-password")
    public String forgotPassword(@RequestParam String email) {

        return service.forgotPassword(email);
    }
}
