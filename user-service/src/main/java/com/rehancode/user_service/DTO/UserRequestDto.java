package com.rehancode.user_service.DTO;

import lombok.Data;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Data
public class UserRequestDto {
    @NotBlank
    @Size(min = 3, max = 50,message="username should be between 3 to 50 characters")
    private String username;
        @NotBlank
    @Email(message = "Please provide a valid email address")
    private String email;
    @NotBlank
    @Size(min = 6, message = "Password must be at least 6 characters long")
    private String password;

}
