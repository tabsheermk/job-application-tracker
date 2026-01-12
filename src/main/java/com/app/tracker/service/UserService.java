package com.app.tracker.service;

import org.springframework.stereotype.Service;
import com.app.tracker.repository.UserRepository;
import com.app.tracker.entity.User;

@Service
public class UserService {
    public UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

}
