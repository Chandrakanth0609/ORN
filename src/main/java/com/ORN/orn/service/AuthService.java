package com.ORN.orn.service;


import com.ORN.orn.dto.request.LoginRequest;
import com.ORN.orn.dto.request.SignupRequest;
import com.ORN.orn.dto.response.AuthResponse;
import com.ORN.orn.dto.response.LoginResponse;
import com.ORN.orn.exception.EmailAlreadyExistsException;
import com.ORN.orn.exception.InvalidCredentialsException;
import com.ORN.orn.model.User;
import com.ORN.orn.repository.UserRepository;
import com.ORN.orn.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    public AuthResponse signup(SignupRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new EmailAlreadyExistsException("Email is already in use.");
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole() != null ? request.getRole() : User.Role.USER);

        User savedUser = userRepository.save(user);

        return AuthResponse.builder()
                .message("User registered successfully!")
                .user(savedUser)
                .build();
    }

    public LoginResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password."));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password.");
        }

        String token = jwtUtil.generateToken(user);

        return LoginResponse.builder()
                .message("Login successful!")
                .token(token)
                .user(user)
                .build();
    }
}