package com.rehancode.user_service.Service;
import java.util.List;
import java.util.stream.Collectors;

import com.rehancode.user_service.DTO.AddressResponseDto;
import com.rehancode.user_service.Repository.AddressRepository;
import com.rehancode.user_service.Repository.UserRepository;

import org.springframework.stereotype.Service;

import com.rehancode.user_service.DTO.AddressRequestDto;
import com.rehancode.user_service.Entity.AddressEntity;
import com.rehancode.user_service.Exceptions.ApiResponse;
import com.rehancode.user_service.Exceptions.ResourceNotFoundException;

@Service
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository) {
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    // Convert entity to DTO
    public AddressResponseDto convertToDto(AddressEntity addressEntity) {
        AddressResponseDto dto = new AddressResponseDto();
        dto.setState(addressEntity.getState());
        dto.setCity(addressEntity.getCity());
        dto.setStreet(addressEntity.getStreet());

        if (addressEntity.getUser() != null) {
            dto.setUserId(addressEntity.getUser().getId());
        }
        return dto;
    }

    // Convert DTO to entity
    public AddressEntity convertToEntity(AddressRequestDto addressRequestDto) {
        AddressEntity entity = new AddressEntity();
        entity.setState(addressRequestDto.getState());
        entity.setCity(addressRequestDto.getCity());
        entity.setStreet(addressRequestDto.getStreet());

        // Throw exception if userId is invalid
        var user = userRepository.findById(addressRequestDto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with ID: " + addressRequestDto.getUserId()));
        entity.setUser(user);

        return entity;
    }

    // Save address
    public ApiResponse<AddressResponseDto> saveAddress(AddressRequestDto addressRequestDto) {
        try {
            AddressEntity addressEntity = convertToEntity(addressRequestDto);
            AddressEntity savedEntity = addressRepository.save(addressEntity);
            AddressResponseDto responseDto = convertToDto(savedEntity);
            return new ApiResponse<>(201, true, "Address saved successfully", responseDto);
        } catch (RuntimeException e) {
            return new ApiResponse<>(400, false, e.getMessage(), null);
        }
    }

    // Get by ID
    public ApiResponse<AddressResponseDto> getAddressById(Long id) {
        return addressRepository.findById(id)
                .map(address -> new ApiResponse<>(200, true, "Address retrieved successfully",
                        convertToDto(address)))
                .orElseGet(() -> new ApiResponse<>(404, false, "Address not found", null));
    }

    // Get all
    public ApiResponse<List<AddressResponseDto>> getAllAddresses() {
        List<AddressResponseDto> responseDtos = addressRepository.findAll().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return new ApiResponse<>(200, true, "Addresses retrieved successfully", responseDtos);
    }
}
