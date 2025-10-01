package com.crio.rent_read.controller;

import jakarta.validation.Valid;
import com.crio.rent_read.dto.auth.LoginRequest;
import com.crio.rent_read.dto.auth.SignupRequest;
import com.crio.rent_read.dto.user.UserResponse;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.service.UserService;
import org.apache.coyote.BadRequestException;
import org.slf4j.*;
import org.springframework.http.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final UserService userService;
    private final AuthenticationManager authenticationManager;
    private static final Logger log = LoggerFactory.getLogger(AuthController.class);

    public AuthController(UserService userService, AuthenticationManager authenticationManager) {
        this.userService = userService; this.authenticationManager = authenticationManager;
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signup(@Valid @RequestBody SignupRequest req) throws BadRequestException {
        User u = userService.signup(req);
        UserResponse resp = UserResponse.builder().id(u.getId()).firstName(u.getFirstName()).lastName(u.getLastName()).email(u.getEmail()).role(u.getRole()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @PostMapping("/login")
    public ResponseEntity<UserResponse> login(@Valid @RequestBody LoginRequest req) throws BadRequestException {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        // no token issued—Basic Auth clients will send creds on each request; this endpoint just validates and returns user info
        User u = userService.findByEmail(req.getEmail());
        UserResponse resp = UserResponse.builder().id(u.getId()).firstName(u.getFirstName()).lastName(u.getLastName()).email(u.getEmail()).role(u.getRole()).build();
        log.info("User logged in: {}", u.getEmail());
        return ResponseEntity.ok(resp);
    }
}
