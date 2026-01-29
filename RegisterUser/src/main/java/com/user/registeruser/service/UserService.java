package com.user.registeruser.service;


import com.user.registeruser.entity.User;
import com.user.registeruser.repository.UserRepository;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private EmailService emailService;

    public User createUser(User user) throws MessagingException {
        user.setVerified(false);
        User savedUser = userRepository.save(user);
        emailService.sendConfirmationEmail(savedUser);
        return savedUser;
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public boolean verifyUser(Long id)
    {
        return userRepository.findById(id)
                .map(user -> {
            user.setVerified(true);
            userRepository.save(user);
            return true;
        })
                .orElse(false);
    }

}
