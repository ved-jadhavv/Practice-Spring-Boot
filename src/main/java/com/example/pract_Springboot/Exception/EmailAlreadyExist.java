package com.example.pract_Springboot.Exception;

public class EmailAlreadyExist extends RuntimeException{
    public EmailAlreadyExist(String message){
        super(message);
    }
}
