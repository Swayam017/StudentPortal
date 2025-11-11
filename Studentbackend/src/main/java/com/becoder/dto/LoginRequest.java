package com.becoder.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String email;   // Login using email
    private String password;
}
