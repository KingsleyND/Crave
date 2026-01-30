package com.crave.CraveApp.auth_users.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    @NotBlank(message = "please enter email")
    @Email(message = "enter valid email format")
    private String email;

    @NotBlank(message = "password cant be empty")
    private String password;
}
