package com.note.taking.controllers;

import com.note.taking.InvalidUsername;
import com.note.taking.models.Users;
import com.note.taking.services.AuthService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping
    public String authenticate(@RequestParam("u") String username,
                               @RequestParam("p") String password) {
        return service.authenticate(username, password);
    }

    @PostMapping("/register")
    public String register(@RequestParam("u") String username,
                           @RequestParam("p") String password) throws InvalidUsername {
        Users u = service.register(username, password);

        return "TEST 2";
    }
}
