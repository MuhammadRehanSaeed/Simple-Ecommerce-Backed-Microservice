package com.rehancode.user_service.Service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import com.rehancode.user_service.DTO.UserRequestDto;
import com.rehancode.user_service.DTO.UserResponseDto;
import com.rehancode.user_service.Entity.UserEntity;
import com.rehancode.user_service.Exceptions.ApiResponse;
import com.rehancode.user_service.Repository.UserRepository;
import com.rehancode.user_service.Exceptions.ResourceNotFoundException;

@Service
public class UserService {

    private final UserRepository userRepository;
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponseDto convertToDto(UserEntity userEntity) {
        UserResponseDto dto = new UserResponseDto();
        dto.setId(userEntity.getId());
        dto.setUsername(userEntity.getUsername());
        dto.setEmail(userEntity.getEmail());
        return dto;
    }
    public UserEntity convertToEntity(UserRequestDto userRequestDto) {
        UserEntity entity = new UserEntity();
        entity.setUsername(userRequestDto.getUsername());
        entity.setEmail(userRequestDto.getEmail());
        entity.setPassword(userRequestDto.getPassword());
        return entity;
    }

    public ApiResponse<UserResponseDto> createUser(UserRequestDto userRequestDto) {
        UserEntity userEntity = convertToEntity(userRequestDto);
        UserEntity savedUser = userRepository.save(userEntity);
        UserResponseDto userResponseDto = convertToDto(savedUser);
        return new ApiResponse<>(201,true, "User created successfully", userResponseDto);
    }
    public ApiResponse<UserResponseDto> getUserById(Long id) {
        UserEntity userEntity = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        UserResponseDto userResponseDto = convertToDto(userEntity);
        return new ApiResponse<>(200,true, "User retrieved successfully", userResponseDto);
    }
    public ApiResponse<List<UserResponseDto>> getAllUsers() {
        List<UserEntity> users = userRepository.findAll();
        List<UserResponseDto> userResponseDtos = users.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
        return new ApiResponse<>(200,true, "Users retrieved successfully", userResponseDtos);
    }




}
