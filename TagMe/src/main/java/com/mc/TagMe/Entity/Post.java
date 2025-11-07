package com.mc.TagMe.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class Post {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String caption;
@Lob
private String image;
@ManyToOne
@JoinColumn(name="user_id",nullable=false)
private User user;
public Post() {
	// TODO Auto-generated constructor stub
}
public Post(Long id, String caption, String image, User user) {
	super();
	this.id = id;
	this.caption = caption;
	this.image = image;
	this.user = user;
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
public String getImage() {
	return image;
}
public void setImage(String image) {
	this.image = image;
}
public User getUser() {
	return user;
}
public void setUser(User user) {
	this.user = user;
}

}
