package com.example.pract_Springboot.Exception;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(int id) {
        super("Student not found with id " + id);
    }
}
