package com.example.websaga.service;

import com.example.websaga.modals.User;
import com.example.websaga.repository.UserRepository;
import com.example.websaga.utils.PasswordUtil;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public User login(String email, String password, HttpSession session) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!PasswordUtil.matchPassword(password, user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        session.setAttribute("LOGGED_IN_USER", user);
        session.setAttribute("ROLE", user.getRole());

        return user;
    }

    public void logout(HttpSession session) {
        session.invalidate();
    }
}
