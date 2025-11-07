package com.mc.TagMe.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mc.TagMe.Entity.Like;
import com.mc.TagMe.Entity.Post;
import com.mc.TagMe.Entity.User;
@Repository
public interface LikeRepo extends JpaRepository<Like,Long> {
	Optional<Like> findByUserAndPost(User user, Post post);
    Long countByPost(Post post);
}
