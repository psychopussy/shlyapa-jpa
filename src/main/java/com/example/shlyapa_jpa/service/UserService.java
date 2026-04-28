package com.example.shlyapa_jpa.service;

import com.example.shlyapa_jpa.model.User;
import com.example.shlyapa_jpa.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    public Optional<User> updateUser(Long id, User user) {
        Optional<User> existingUser = userRepository.findById(id);
        if (existingUser.isEmpty()) {
            return Optional.empty();
        }

        User userToUpdate = existingUser.get();
        userToUpdate.setName(user.getName());
        userToUpdate.setEmail(user.getEmail());

        if (user.getCreatedAt() != null) {
            userToUpdate.setCreatedAt(user.getCreatedAt());
        }

        User updatedUser = userRepository.save(userToUpdate);
        return Optional.of(updatedUser);
    }

    public boolean deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            return false;
        }
        userRepository.deleteById(id);
        return true;
    }
}
