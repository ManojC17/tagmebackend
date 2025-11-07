package com.mc.TagMe.DTO;

public class PostResponseDTO {
private Long id;
private String caption;
private String imageBase64;
private String userName;
private String userProfilePhoto;
private Long likesCount;
public PostResponseDTO() {
	// TODO Auto-generated constructor stub
}
public PostResponseDTO(Long id, String caption, String imageBase64, String userName, String userProfilePhoto,
		Long likesCount) {
	super();
	this.id = id;
	this.caption = caption;
	this.imageBase64 = imageBase64;
	this.userName = userName;
	this.userProfilePhoto = userProfilePhoto;
	this.likesCount = likesCount;
}
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCaption() {
	return caption;
}
public void setCaption(String caption) {
	this.caption = caption;
}
public String getImageBase64() {
	return imageBase64;
}
public void setImageBase64(String imageBase64) {
	this.imageBase64 = imageBase64;
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getUserProfilePhoto() {
	return userProfilePhoto;
}
public void setUserProfilePhoto(String userProfilePhoto) {
	this.userProfilePhoto = userProfilePhoto;
}
public Long getLikesCount() {
	return likesCount;
}
public void setLikesCount(Long likesCount) {
	this.likesCount = likesCount;
}

}
