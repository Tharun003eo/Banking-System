package com.capstone.banking_system.service;

import com.capstone.banking_system.entity.User;
import com.capstone.banking_system.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    // create new user
    public User createUser(User user) {
        return userRepository.save(user);
    }

    // get user by id
    public User getUser(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}