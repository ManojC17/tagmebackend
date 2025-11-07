package com.mc.TagMe.Service;

import java.util.List;

import com.mc.TagMe.DTO.PostRequestDTO;
import com.mc.TagMe.DTO.PostResponseDTO;
import com.mc.TagMe.Entity.User;

public interface PostService {

PostResponseDTO createPost(PostRequestDTO dto, User user);
List<PostResponseDTO> getAllPosts();
List<PostResponseDTO> getPostsByUser(User user);
}
