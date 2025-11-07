package com.mc.TagMe.DTO;

public class LikeRequestDTO {
private Long postId;

public LikeRequestDTO() {
	// TODO Auto-generated constructor stub
}

public LikeRequestDTO(Long postId) {
	super();
	this.postId = postId;
}

public Long getPostId() {
	return postId;
}

public void setPostId(Long postId) {
	this.postId = postId;
}

}
