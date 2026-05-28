package com.example.smarthouse.model.dto.request;

public class RegisterRequest {
    private String username;
    private String email;
    private String hashPassword;

    public RegisterRequest(String username, String email, String hashPassword) {
        this.username = username;
        this.email = email;
        this.hashPassword = hashPassword;
    }
}