package com.crio.rent_read.dto.user;



import lombok.*;
import com.crio.rent_read.entity.Role;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class UserResponse {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private Role role;
}
