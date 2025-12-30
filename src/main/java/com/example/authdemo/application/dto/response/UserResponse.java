package com.example.authdemo.application.dto.response;

import lombok.Data;


@Data
public class UserResponse {
    private String username;
    private String password;
    private String role;
}
