package com.demo.lms.service;

import com.demo.lms.persistence.entity.User;
import com.demo.lms.persistence.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public boolean login(String userid, String password) {
        Optional<User> user = userRepository.findByUserid(userid);
        return user.isPresent() && user.get().getPassword().equals(password);
    }

    public boolean addUser(User user) {

        // check if username already exists
        if (userRepository.findByUserid(user.getUserid()).isPresent()) {
            return false;
        }
        // save to database
        userRepository.save(user);

        return true;
    }

    public boolean updateUser(User user) {
        try {
            // Fetch existing user by ID
            User existingUser = userRepository.findByUserid(user.getUserid())
                    .orElseThrow(() ->
                            new RuntimeException("User not found with id " + user.getUserid()));

            // Update fields
            existingUser.setUsername(user.getUsername());
            existingUser.setPassword(user.getPassword());
            existingUser.setEmail(user.getEmail());
            existingUser.setStatus(user.getStatus());

            // Save updated user
            userRepository.save(existingUser);
            return true;

        } catch (Exception e) {
            e.printStackTrace(); // optional: log exception
            return false;
        }
    }

    @Override
    public boolean deleteUser(User user) {
        return false;
    }

    @Override
    public boolean deleteUser(String userid) {

        Optional<User> userOpt = userRepository.findByUserid(userid);

        if (userOpt.isPresent()) {
            userRepository.delete(userOpt.get());
            return true;   // deleted
        }

        return false;      // user not found
    }
}


