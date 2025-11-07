package com.mc.TagMe.ServiceImpl;

import java.util.List;
import java.util.ArrayList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mc.TagMe.DTO.PostRequestDTO;
import com.mc.TagMe.DTO.PostResponseDTO;
import com.mc.TagMe.Entity.Post;
import com.mc.TagMe.Entity.User;
import com.mc.TagMe.Repository.LikeRepo;
import com.mc.TagMe.Repository.PostRepo;
import com.mc.TagMe.Service.PostService;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepo postRepo;

    @Autowired
    private LikeRepo likeRepo;

    @Override
    public PostResponseDTO createPost(PostRequestDTO dto, User user) {
        // Create Post entity
        Post post = new Post();
        post.setCaption(dto.getCaption());
        post.setImage(dto.getImageBae64());
        post.setUser(user);

        // Save to DB
        Post saved = postRepo.save(post);

        // Prepare response
        PostResponseDTO response = new PostResponseDTO();
        response.setId(saved.getId());
        response.setCaption(saved.getCaption());
        response.setImageBase64(saved.getImage());
        response.setUserName(user.getName());
        response.setUserProfilePhoto(user.getProfilePhoto());
        response.setLikesCount(0L); // new post → 0 likes

        return response;
    }

    @Override
    public List<PostResponseDTO> getAllPosts() {
        List<Post> posts = postRepo.findAll();
        List<PostResponseDTO> responses = new ArrayList<>();

        for (Post post : posts) {
            PostResponseDTO dto = new PostResponseDTO();
            dto.setId(post.getId());
            dto.setCaption(post.getCaption());
            dto.setImageBase64(post.getImage());
            dto.setUserName(post.getUser().getName());
            dto.setUserProfilePhoto(post.getUser().getProfilePhoto());
            dto.setLikesCount(likeRepo.countByPost(post));
            responses.add(dto);
        }

        return responses;
    }

    @Override
    public List<PostResponseDTO> getPostsByUser(User user) {
        List<Post> posts = postRepo.findByUser(user);
        List<PostResponseDTO> responses = new ArrayList<>();

        for (Post post : posts) {
            PostResponseDTO dto = new PostResponseDTO();
            dto.setId(post.getId());
            dto.setCaption(post.getCaption());
            dto.setImageBase64(post.getImage());
            dto.setUserName(post.getUser().getName());
            dto.setUserProfilePhoto(post.getUser().getProfilePhoto());
            dto.setLikesCount(likeRepo.countByPost(post));
            responses.add(dto);
        }

        return responses;
    }
}
