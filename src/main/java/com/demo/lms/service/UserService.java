package com.demo.lms.service;

import com.demo.lms.persistence.entity.User;
import com.demo.lms.persistence.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public interface UserService {

    public boolean login(String userid, String password);

    public boolean addUser(User user);

    public boolean updateUser(User user);

    public boolean deleteUser(User user);

    public boolean deleteUser(String userid);

}


