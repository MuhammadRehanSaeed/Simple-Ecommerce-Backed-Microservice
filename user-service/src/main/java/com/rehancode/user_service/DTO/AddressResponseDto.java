package com.rehancode.user_service.DTO;
import lombok.Data;
@Data
public class AddressResponseDto {
    private String state;
    private String city;
    private String street;
    private Long userId;

}
