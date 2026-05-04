package com.enterprise.lending.user_service.service;

import com.enterprise.lending.user_service.entity.User;
import com.enterprise.lending.user_service.repository.UserRepository;
import com.enterprise.lending.user_service.util.JWTUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JWTUtil jwtUtil;


    public String registerUser(User newUser) {

        newUser.setPassword(passwordEncoder.encode(newUser.getPassword()));
        userRepository.save(newUser);

        return "User Registered Successfully!";
    }

    public String loginUser(String email, String rawPassword){

    User user=userRepository.findByEmail(email).orElseThrow(() -> new RuntimeException("User not found with this email!"));

        if (passwordEncoder.matches(rawPassword, user.getPassword())) {

            return jwtUtil.generateToken(email,user.getRole());

        } else {
            throw new RuntimeException("Invalid Password!");
        }

    }
}
