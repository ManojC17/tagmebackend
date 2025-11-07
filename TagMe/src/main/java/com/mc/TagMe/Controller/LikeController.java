package com.mc.TagMe.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mc.TagMe.DTO.LikeRequestDTO;
import com.mc.TagMe.DTO.LikeResponseDTO;
import com.mc.TagMe.Entity.User;
import com.mc.TagMe.Service.LikeService;
import com.mc.TagMe.Service.UserService;

import java.security.Principal;

@RestController
@RequestMapping("/api/likes")
@CrossOrigin
public class LikeController {

    @Autowired
    private LikeService likeService;

    @Autowired
    private UserService userService;

    // 🔹 Toggle like/unlike
    @PostMapping
    public LikeResponseDTO toggleLike(@RequestBody LikeRequestDTO dto, Principal principal) {
        User user = userService.getUserByEmail(principal.getName());
        return likeService.toggleLike(dto, user);
    }
}
