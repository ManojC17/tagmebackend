package com.mc.TagMe.Service;

import com.mc.TagMe.DTO.UserLoginDTO;
import com.mc.TagMe.DTO.UserRegisterDTO;
import com.mc.TagMe.DTO.UserResponseDTO;
import com.mc.TagMe.Entity.User;

public interface UserService {
UserResponseDTO registerUser(UserRegisterDTO userRegisterDTO);
UserResponseDTO loginUser(UserLoginDTO userLoginDTO);
User getUserByEmail(String email);
}
