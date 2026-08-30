package com.examly.springapp.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.examly.springapp.entity.User;
import com.examly.springapp.exception.DuplicateClaimException;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.repository.UserRepository;
import com.examly.springapp.service.UserService;
import com.examly.springapp.service.ValidationUtil;

@Service
public class UserServiceImpl implements UserService {

   @Autowired
private UserRepository userRepository;

@Autowired
private ValidationUtil validationUtil;

@Autowired
private PasswordEncoder passwordEncoder;

    @Override
    public User createUser(User user) {
        validationUtil.validateName(user.getName());
        validationUtil.validatePhone(user.getPhoneNumber());

        if (userRepository.existsByEmail(user.getEmail())) {
            throw new DuplicateClaimException("This email is already registered");
        }

        if (user.getIsActive() == null) {
    user.setIsActive(true);
}

if (user.getPasswordHash() != null && !user.getPasswordHash().isBlank()) {
    user.setPasswordHash(passwordEncoder.encode(user.getPasswordHash()));
}

return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);

        validationUtil.validateName(user.getName());
        validationUtil.validatePhone(user.getPhoneNumber());

        existing.setName(user.getName());
        existing.setPhoneNumber(user.getPhoneNumber());
        existing.setEmail(user.getEmail());
        existing.setRole(user.getRole());
        existing.setIsActive(user.getIsActive());

        return userRepository.save(existing);
    }

    @Override
    public void deleteUser(Long id) {
        User existing = getUserById(id);
        userRepository.delete(existing);
    }
}
