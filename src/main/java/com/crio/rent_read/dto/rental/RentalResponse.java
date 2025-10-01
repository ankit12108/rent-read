package com.crio.rent_read.dto.rental;

import lombok.*;

import java.time.LocalDateTime;
import com.crio.rent_read.dto.book.BookResponse;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class RentalResponse {
    private Long id;
    private BookResponse book;
    private LocalDateTime rentedAt;
    private LocalDateTime returnDate;
}
