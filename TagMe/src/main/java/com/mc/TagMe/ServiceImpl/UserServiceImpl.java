package com.mc.TagMe.ServiceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.mc.TagMe.DTO.UserLoginDTO;
import com.mc.TagMe.DTO.UserRegisterDTO;
import com.mc.TagMe.DTO.UserResponseDTO;
import com.mc.TagMe.Entity.User;
import com.mc.TagMe.Repository.UserRepo;
import com.mc.TagMe.Security.JwtUtil;
import com.mc.TagMe.Service.UserService;
@Service
public class UserServiceImpl implements UserService {
@Autowired
private UserRepo userRepo;
@Autowired
PasswordEncoder pass;
@Autowired
private JwtUtil jwtUtil;
	@Override
	public UserResponseDTO registerUser(UserRegisterDTO userRegisterDTO) {
if(userRepo.findByEmail(userRegisterDTO.getEmail()).isPresent()) {
	throw new RuntimeException("Email Already Registered");
}
User user=new User();
user.setName(userRegisterDTO.getName());
user.setEmail(userRegisterDTO.getEmail());
user.setPassword(pass.encode(userRegisterDTO.getPassword()));

User registerdUser=userRepo.save(user);

UserResponseDTO userRes=new UserResponseDTO();
userRes.setName(registerdUser.getName());
userRes.setEmail(registerdUser.getEmail());
userRes.setProfilephoto(registerdUser.getProfilePhoto());
		return userRes;
	}

	@Override
	public UserResponseDTO loginUser(UserLoginDTO userLoginDTO) {
		User user=userRepo.findByEmail(userLoginDTO.getEmail()).orElseThrow(()->new RuntimeException("Email not found "));
		if(!pass.matches(userLoginDTO.getPassword(), user.getPassword())) {
			throw new RuntimeException("Incorrect Password ");
		}
		String token=jwtUtil.generateToken(user.getEmail());
		UserResponseDTO userRes=new UserResponseDTO();
		userRes.setId(user.getId());
		userRes.setName(user.getName());
		userRes.setEmail(user.getEmail());
		userRes.setProfilephoto(user.getProfilePhoto());
		userRes.setToken(token);;
		return userRes;
	}

	@Override
	public User getUserByEmail(String email) {
		// TODO Auto-generated method stub
		return userRepo.findByEmail(email).orElseThrow(()->new RuntimeException("Email not Found"+email));
	}

}
