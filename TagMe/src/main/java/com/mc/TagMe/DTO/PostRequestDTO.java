package com.mc.TagMe.DTO;

public class PostRequestDTO {
	private String caption;
	private String imageBae64;
	public PostRequestDTO() {
		// TODO Auto-generated constructor stub
	}
	public PostRequestDTO(String caption, String imageBae64) {
		super();
		this.caption = caption;
		this.imageBae64 = imageBae64;
	}
	public String getCaption() {
		return caption;
	}
	public void setCaption(String caption) {
		this.caption = caption;
	}
	public String getImageBae64() {
		return imageBae64;
	}
	public void setImageBae64(String imageBae64) {
		this.imageBae64 = imageBae64;
	}

}
