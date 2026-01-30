package com.crave.CraveApp.auth_users.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class RegistrationRequest {

    @NotBlank(message = "Please enter name")
    private String name;

    @NotBlank(message = "please enter email")
    @Email(message = "enter valid email")
    private String email;

    @NotBlank(message = "password cant be empty")
    @Size(min = 4,message = "password size cant be less than 5 characters")
    private String password;

    @NotBlank(message = "address is required")
    private String address;

    @NotBlank(message ="Phone number is required")
    private String phoneNumber;

    private List<String> roles;


}
