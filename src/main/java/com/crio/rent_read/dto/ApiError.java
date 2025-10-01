package com.crio.rent_read.dto;

import lombok.*;
import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ApiError {
    private String message;
    private String httpStatus;
    private LocalDateTime localDateTime;
}
