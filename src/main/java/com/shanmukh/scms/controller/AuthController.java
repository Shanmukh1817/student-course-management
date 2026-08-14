package com.shanmukh.scms.controller;

import com.shanmukh.scms.dto.RegisterRequest;
import com.shanmukh.scms.model.AppUser;
import com.shanmukh.scms.model.Role;
import com.shanmukh.scms.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register/admin")
    @ResponseStatus(HttpStatus.CREATED)
    public AppUser registerAdmin(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, Role.ADMIN);
    }

    @PostMapping("/register/student")
    @ResponseStatus(HttpStatus.CREATED)
    public AppUser registerStudent(@Valid @RequestBody RegisterRequest request) {
        return authService.register(request, Role.STUDENT);
    }
}
