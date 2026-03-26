package com.booking.booking_system.controller;

import com.booking.booking_system.dto.UserDTO;
import com.booking.booking_system.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @PostMapping
    public UserDTO addUser(@RequestBody UserDTO dto) {
        return userService.addUser(dto);
    }
}
