package com.shopeasy.shopeasy.user.dto;

import com.shopeasy.shopeasy.common.entity.BaseEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
public class RegisterRequestDTO  {

    @NotBlank(message = "Name is required")
    @Size(min=2,max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotBlank(message = "email is required")
    @Email(message = "please provide the valid email address")
    private String email;

   @NotBlank(message = "password is required")
   @Size(min=8,max = 20,message = "Password must be be between 8 and 20 characters ")
    private String password;


}
