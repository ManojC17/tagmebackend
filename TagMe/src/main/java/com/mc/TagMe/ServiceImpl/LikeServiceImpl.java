package com.mc.TagMe.ServiceImpl;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mc.TagMe.DTO.LikeRequestDTO;
import com.mc.TagMe.DTO.LikeResponseDTO;
import com.mc.TagMe.Entity.Like;
import com.mc.TagMe.Entity.Post;
import com.mc.TagMe.Entity.User;
import com.mc.TagMe.Repository.LikeRepo;
import com.mc.TagMe.Repository.PostRepo;
import com.mc.TagMe.Service.LikeService;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private LikeRepo likeRepo;

    @Autowired
    private PostRepo postRepo;

    @Override
    public LikeResponseDTO toggleLike(LikeRequestDTO dto, User user) {
        // Find post
        Post post = postRepo.findById(dto.getPostId())
                .orElseThrow(() -> new RuntimeException("Post not found"));

        // Check if user already liked
        Optional<Like> existingLike = likeRepo.findByUserAndPost(user, post);

        boolean liked;

        if (existingLike.isPresent()) {
            // Unlike → delete record
            likeRepo.delete(existingLike.get());
            liked = false;
        } else {
            // Like → save new record
            Like like = new Like();
            like.setUser(user);
            like.setPost(post);
            likeRepo.save(like);
            liked = true;
        }

        // Count total likes for the post
        Long totalLikes = likeRepo.countByPost(post);

        // Prepare response DTO
        LikeResponseDTO response = new LikeResponseDTO();
        response.setPostId(post.getId());
        response.setTotalLikes(totalLikes);
        response.setLiked(liked);

        return response;
    }
}
