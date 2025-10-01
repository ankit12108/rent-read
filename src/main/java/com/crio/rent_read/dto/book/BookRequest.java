package com.crio.rent_read.dto.book;


import jakarta.validation.constraints.NotBlank;
import lombok.*;
import com.crio.rent_read.entity.AvailabilityStatus;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookRequest {
    @NotBlank private String title;
    @NotBlank private String author;
    private String genre;
    private AvailabilityStatus availabilityStatus;
}
