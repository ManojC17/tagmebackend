package com.mc.TagMe.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserLoginDTO {
	@Email
private String email;
	@NotBlank
private String password;
	public UserLoginDTO() {
		// TODO Auto-generated constructor stub
	}
	public UserLoginDTO(@Email String email, @NotBlank String password) {
		super();
		this.email = email;
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	
}
