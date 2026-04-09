package com.shopeasy.shopeasy.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateRequestDTO {
    @Email(message = "please enter the valid email address")
    private String email;

    @Size(min = 8, max = 20,message = "password must be between 8 and 20 characters")
    private String password;


}
