package com.fitness.userservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Email is Required")
    @Email(message = "Invalide Email Formate")
    private String email;

    @NotBlank(message = "Password Is Required")
    @Size(min = 6 , message = "Password Must Have Atleast 6 Characters")
    private String password;
    private String firstName;
    private String lastName;

}

