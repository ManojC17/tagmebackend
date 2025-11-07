package com.mc.TagMe.Controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mc.TagMe.DTO.UserLoginDTO;
import com.mc.TagMe.DTO.UserRegisterDTO;
import com.mc.TagMe.DTO.UserResponseDTO;
import com.mc.TagMe.Service.UserService;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    // 🔹 Register new user
    @PostMapping("/register")
    public UserResponseDTO register(@RequestBody UserRegisterDTO dto) {
        return userService.registerUser(dto);
    }

    // 🔹 Login existing user
    @PostMapping("/login")
    public UserResponseDTO login(@RequestBody UserLoginDTO dto) {
        return userService.loginUser(dto);
    }
}
