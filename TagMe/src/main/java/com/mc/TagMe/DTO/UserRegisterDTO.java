package com.mc.TagMe.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class UserRegisterDTO {
	@NotBlank
private String name;
	@Email
private String email;
	@NotBlank
private String password;
	public UserRegisterDTO() {
		// TODO Auto-generated constructor stub
	}
	public UserRegisterDTO(@NotBlank String name, @Email String email, @NotBlank String password) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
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
