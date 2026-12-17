package com.example.pract_Springboot.Configuration;

import com.example.pract_Springboot.Entity.Users;
import com.example.pract_Springboot.Repository.UserRepo;
import com.example.pract_Springboot.Role;
import com.example.pract_Springboot.Security.JwtService;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.time.Duration;

@Component
public class OAuth2LoginSuccessHandler
        implements AuthenticationSuccessHandler {

    private final UserRepo userRepo;
    private final JwtService jwtService;

    public OAuth2LoginSuccessHandler(
            UserRepo userRepo,
            JwtService jwtService) {

        this.userRepo = userRepo;
        this.jwtService = jwtService;
    }

    @Override
    public void onAuthenticationSuccess(
            HttpServletRequest request,
            HttpServletResponse response,
            Authentication authentication)
            throws IOException, ServletException {

        // 1. Get Google user
        OAuth2User googleUser =
                (OAuth2User) authentication.getPrincipal();

        // 2. Extract email
        String email = googleUser.getAttribute("email");

        Boolean emailVerified =
                googleUser.getAttribute("email_verified");

        if (email == null || !Boolean.TRUE.equals(emailVerified)) {
            response.sendError(401, "Google email is not verified");
            return;
        }

        // 3. Find existing user or register new user
        Users user = userRepo.findByEmail(email)
                .orElseGet(() -> {

                    Users newUser = new Users();

                    newUser.setEmail(email);
                    newUser.setRole(Role.STUDENTS);

                    return userRepo.save(newUser);
                });

        // 4. Generate your application's JWT
        String token = jwtService.generateToken(user.getEmail());

        // 5. Store JWT in HttpOnly cookie
        ResponseCookie cookie = ResponseCookie
                .from("access_token", token)
                .httpOnly(true)
                .secure(false) // Local development only
                .path("/")
                .sameSite("Lax")
                .maxAge(Duration.ofHours(1))
                .build();

        response.addHeader(
                HttpHeaders.SET_COOKIE,
                cookie.toString()
        );

        // 6. Redirect to React
        response.sendRedirect(
                "http://localhost:5173/oauth2/success"
        );
    }
}