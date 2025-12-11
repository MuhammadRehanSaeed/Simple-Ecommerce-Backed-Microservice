package com.rehancode.user_service.DTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddressRequestDto {
    @NotBlank
    @Size(min = 2, max = 50, message = "State should be between 2 to 50 characters")
    private String state;
    @NotBlank
    @Size(min = 2, max = 50, message = "State should be between 2 to 50 characters")
    private String city;
    @NotBlank
    @Size(min = 2, max = 50, message = "State should be between 2 to 50 characters")
    private String street;
    @NotNull
    private Long userId;

}
