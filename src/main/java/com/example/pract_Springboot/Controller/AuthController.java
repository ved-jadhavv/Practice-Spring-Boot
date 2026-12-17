package com.example.pract_Springboot.Controller;

import com.example.pract_Springboot.DTO.RequestDto;
import com.example.pract_Springboot.DTO.ResponseDto;
import com.example.pract_Springboot.Service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<ResponseDto> register(@RequestBody RequestDto requestDto) {

        ResponseDto r = authService.register(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(r);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody RequestDto requestDto) {

        String r = authService.login(requestDto);
        if(r == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(r);
    }
}
