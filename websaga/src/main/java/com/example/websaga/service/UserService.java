package com.example.websaga.service;

import com.example.websaga.modals.User;
import com.example.websaga.repository.UserRepository;
import com.example.websaga.utils.PasswordUtil;
import com.example.websaga.utils.RandomPasswordUtil;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Transactional
public class UserService {

    private final UserRepository userRepo;

    public UserService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    // CREATE USER (Admin / Faculty)
    public User createUser(User user) {
        String rawPassword = RandomPasswordUtil.generate(10);
        user.setPassword(PasswordUtil.hashPassword(rawPassword));
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public User getUser(Long id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User updateUser(Long id, User updated) {
        User user = getUser(id);
        user.setName(updated.getName());
        user.setPhone(updated.getPhone());
        user.setHonorific(updated.getHonorific());
        return userRepo.save(user);
    }

    public void toggleStatus(Long id) {
        User user = getUser(id);
        user.setActive(!user.isActive());
        userRepo.save(user);
    }

    public void changePassword(Long userId, String newPassword) {
        User user = getUser(userId);
        user.setPassword(PasswordUtil.hashPassword(newPassword));
        userRepo.save(user);
    }
}
