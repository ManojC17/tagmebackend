package com.mc.TagMe.Service;

import com.mc.TagMe.DTO.LikeRequestDTO;
import com.mc.TagMe.DTO.LikeResponseDTO;
import com.mc.TagMe.Entity.User;

public interface LikeService {
    LikeResponseDTO toggleLike(LikeRequestDTO dto, User user);

}
