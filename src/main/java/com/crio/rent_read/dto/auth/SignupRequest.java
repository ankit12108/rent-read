package com.crio.rent_read.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import com.crio.rent_read.entity.Role;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SignupRequest {
    @Email @NotBlank private String email;
    @NotBlank @Size(min = 6) private String password;
    private String firstName;
    private String lastName;
    private Role role; // optional
}
