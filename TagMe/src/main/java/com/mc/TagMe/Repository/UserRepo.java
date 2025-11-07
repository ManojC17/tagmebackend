package com.mc.TagMe.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mc.TagMe.Entity.User;
@Repository
public interface UserRepo extends JpaRepository<User,Long>{
Optional<User>findByEmail(String email);
}
