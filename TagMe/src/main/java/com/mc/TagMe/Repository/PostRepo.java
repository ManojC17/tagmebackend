package com.mc.TagMe.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.mc.TagMe.Entity.Post;
import com.mc.TagMe.Entity.User;
@Repository
public interface PostRepo extends JpaRepository<Post,Long> {
	List<Post>findByUser(User user);
	
}
