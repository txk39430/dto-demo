package com.example.dto.controller;

import com.example.dto.dto.UserCreateDTO;
import com.example.dto.dto.UserLocationDTO;
import com.example.dto.service.UserService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/users-location")
    public List<UserLocationDTO> getAllUserLocations(){
        return userService.getAllUserLocations();
    }

    @PostMapping("/users")
    public UserLocationDTO createUser(@Valid @RequestBody UserCreateDTO dto) {
        return userService.createUser(dto);
    }
}
