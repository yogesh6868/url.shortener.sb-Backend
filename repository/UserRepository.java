package com.url.url.shortner.sb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.url.url.shortner.sb.models.User;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);

}
