package com.shopeasy.shopeasy.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequestDTO {

    @NotBlank(message = "please enter your email address")
    @Email(message = "please enter your valid email address")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 8,max = 20,message = "Password must be between 8 and 20 characters")
    private String password;

}
