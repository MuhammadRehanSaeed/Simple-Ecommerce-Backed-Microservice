package com.rehancode.user_service.Controller;

import com.rehancode.user_service.DTO.UserRequestDto;
import com.rehancode.user_service.DTO.UserResponseDto;
import com.rehancode.user_service.Exceptions.ApiResponse;
import com.rehancode.user_service.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("create")
    public ResponseEntity<ApiResponse<UserResponseDto>> createUser(@Valid @RequestBody UserRequestDto userRequestDto) {
        ApiResponse<UserResponseDto> response = userService.createUser(userRequestDto);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }


    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<UserResponseDto>> getUserById(@PathVariable Long id) {
        ApiResponse<UserResponseDto> response = userService.getUserById(id);
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }


    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponseDto>>> getAllUsers() {
        ApiResponse<List<UserResponseDto>> response = userService.getAllUsers();
        return new ResponseEntity<>(response, HttpStatus.valueOf(response.getStatus()));
    }

}
