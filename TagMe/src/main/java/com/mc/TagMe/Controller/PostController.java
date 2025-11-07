package com.mc.TagMe.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mc.TagMe.DTO.PostRequestDTO;
import com.mc.TagMe.DTO.PostResponseDTO;
import com.mc.TagMe.Entity.User;
import com.mc.TagMe.Service.PostService;
import com.mc.TagMe.Service.UserService;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/posts")
@CrossOrigin
public class PostController {

    @Autowired
    private PostService postService;

    @Autowired
    private UserService userService;

    // 🔹 Create a new post (JWT required)
    @PostMapping
    public PostResponseDTO createPost(@RequestBody PostRequestDTO dto, Principal principal) {
        // get email from JWT token automatically
        User user = userService.getUserByEmail(principal.getName());
        return postService.createPost(dto, user);
    }

    // 🔹 Get all posts (feed)
    @GetMapping
    public List<PostResponseDTO> getAllPosts() {
        return postService.getAllPosts();
    }

    // 🔹 Get my posts
    @GetMapping("/me")
    public List<PostResponseDTO> getMyPosts(Principal principal) {
        User user = userService.getUserByEmail(principal.getName());
        return postService.getPostsByUser(user);
    }
}
