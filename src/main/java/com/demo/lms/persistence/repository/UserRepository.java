package com.demo.lms.persistence.repository;

import com.demo.lms.persistence.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, String> {

    Optional<User> findByUserid(String userid);

    Optional<User> findByUsername(String username);

}
