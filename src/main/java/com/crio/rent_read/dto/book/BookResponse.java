package com.crio.rent_read.dto.book;


import lombok.*;
import com.crio.rent_read.entity.AvailabilityStatus;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookResponse {
    private Long id;
    private String title;
    private String author;
    private String genre;
    private AvailabilityStatus availabilityStatus;
}

