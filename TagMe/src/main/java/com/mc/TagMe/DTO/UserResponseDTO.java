package com.mc.TagMe.DTO;

public class UserResponseDTO {
private Long id;
private String name;
private String email;
private String profilephoto;
private String token;
public UserResponseDTO() {
	// TODO Auto-generated constructor stub
}
public UserResponseDTO(Long id, String name, String email, String profilephoto,String token) {
	super();
	this.id = id;
	this.name = name;
	this.email = email;
	this.profilephoto = profilephoto;
	this.token=token;
}
public String getToken() {
	return token;
}
public void setToken(String token) {
	this.token = token;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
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
public String getProfilephoto() {
	return profilephoto;
}
public void setProfilephoto(String profilephoto) {
	this.profilephoto = profilephoto;
}

}
