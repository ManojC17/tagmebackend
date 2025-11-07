package com.mc.TagMe.DTO;

public class LikeResponseDTO {
private Long postId;
private Long totalLikes;
private boolean liked;
public LikeResponseDTO() {
	// TODO Auto-generated constructor stub
}
public LikeResponseDTO(Long postId, Long totalLikes, boolean liked) {
	super();
	this.postId = postId;
	this.totalLikes = totalLikes;
	this.liked = liked;
}
public Long getPostId() {
	return postId;
}
public void setPostId(Long postId) {
	this.postId = postId;
}
public Long getTotalLikes() {
	return totalLikes;
}
public void setTotalLikes(Long totalLikes) {
	this.totalLikes = totalLikes;
}
public boolean isLiked() {
	return liked;
}
public void setLiked(boolean liked) {
	this.liked = liked;
}

}
