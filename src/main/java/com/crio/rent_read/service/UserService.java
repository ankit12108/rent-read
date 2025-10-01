package com.crio.rent_read.service;

import com.crio.rent_read.dto.auth.SignupRequest;
import com.crio.rent_read.entity.Role;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.repository.UserRepository;
import org.apache.coyote.BadRequestException;
import org.slf4j.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository; this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User signup(SignupRequest req) throws BadRequestException {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new BadRequestException("Email already in use");
        }
        User u = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .role(req.getRole() == null ? Role.USER : req.getRole())
                .build();
        User saved = userRepository.save(u);
        log.info("Created user {}", saved.getEmail());
        return saved;
    }

    public User findByEmail(String email) throws BadRequestException {
        return userRepository.findByEmail(email).orElseThrow(() -> new BadRequestException("User not found"));
    }
}

