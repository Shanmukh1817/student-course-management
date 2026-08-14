package com.shanmukh.scms.service;

import com.shanmukh.scms.dto.RegisterRequest;
import com.shanmukh.scms.exception.DuplicateResourceException;
import com.shanmukh.scms.model.AppUser;
import com.shanmukh.scms.model.Role;
import com.shanmukh.scms.repository.AppUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AppUser register(RegisterRequest request, Role role) {
        appUserRepository.findByUsername(request.getUsername()).ifPresent(u -> {
            throw new DuplicateResourceException("Username already taken");
        });
        AppUser user = new AppUser();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEmail(request.getEmail());
        user.setRole(role);
        return appUserRepository.save(user);
    }
}
