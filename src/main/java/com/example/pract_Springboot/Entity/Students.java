package com.example.pract_Springboot.Entity;

import com.example.pract_Springboot.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private int age;
    private String email;
    @Column(nullable = false)
    private String password;
    private Role role;
}
