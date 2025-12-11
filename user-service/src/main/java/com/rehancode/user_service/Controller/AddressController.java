package com.rehancode.user_service.Controller;

import com.rehancode.user_service.DTO.AddressRequestDto;
import com.rehancode.user_service.DTO.AddressResponseDto;
import com.rehancode.user_service.Exceptions.ApiResponse;
import com.rehancode.user_service.Service.AddressService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address")
public class AddressController {

    private final AddressService addressService;

    public AddressController(AddressService addressService) {
        this.addressService = addressService;
    }

    // CREATE ADDRESS
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<AddressResponseDto>> addAddress(
            @Valid @RequestBody AddressRequestDto addressRequestDto) {

        ApiResponse<AddressResponseDto> apiResponse = addressService.saveAddress(addressRequestDto);
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }

    // GET ONE ADDRESS BY ID
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<AddressResponseDto>> getAddress(@PathVariable Long id) {
        ApiResponse<AddressResponseDto> apiResponse = addressService.getAddressById(id);
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }

    // GET ALL ADDRESSES
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<AddressResponseDto>>> getAllAddresses() {
        ApiResponse<List<AddressResponseDto>> apiResponse = addressService.getAllAddresses();
        return ResponseEntity.status(apiResponse.getStatus()).body(apiResponse);
    }
}
