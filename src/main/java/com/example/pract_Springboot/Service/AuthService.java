package com.example.pract_Springboot.Service;

import com.example.pract_Springboot.DTO.RequestDto;
import com.example.pract_Springboot.DTO.ResponseDto;
import com.example.pract_Springboot.Entity.Users;
import com.example.pract_Springboot.Repository.UserRepo;
import com.example.pract_Springboot.Role;
import com.example.pract_Springboot.Security.JwtService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepo repo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authManager;
    @Autowired
    private JwtService  jwtService;

    // Helper method
    private ResponseDto toResponse(Users user) {
        return new ResponseDto(user.getEmail(), user.getRole());
    }

    public ResponseDto register(RequestDto requestDto) {

        Users user = new Users();

        user.setEmail(requestDto.email());
        user.setPassword(passwordEncoder.encode(requestDto.password()));
        user.setRole(Role.STUDENTS);

        Users saved = repo.save(user);
        return toResponse(saved);
    }

    public String login(RequestDto requestDto) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(requestDto.email(),requestDto.password()));

        if(auth.isAuthenticated())
            return jwtService.generateToken(requestDto.email());


        throw new RuntimeException("Authentication failed");
    }

};
