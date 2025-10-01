package com.crio.rent_read.controller;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import com.crio.rent_read.dto.book.BookResponse;
import com.crio.rent_read.dto.rental.RentalResponse;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.service.RentalService;

@RestController
@RequestMapping("/rentals")
public class RentalController {
    private final RentalService rentalService;
    public RentalController(RentalService rentalService) { this.rentalService = rentalService; }

    @PostMapping("/users/{userId}/books/{bookId}")
    public ResponseEntity<RentalResponse> rentBook(@PathVariable Long userId, @PathVariable Long bookId) {
        Rental r = rentalService.rentBook(userId, bookId);
        RentalResponse resp = toResp(r);
        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @GetMapping("/active-rentals/users/{userId}")
    public ResponseEntity<List<RentalResponse>> activeRentals(@PathVariable Long userId) {
        List<Rental> list = rentalService.getActiveRentals(userId);
        List<RentalResponse> res = list.stream().map(this::toResp).collect(Collectors.toList());
        return ResponseEntity.ok(res);
    }

    @PutMapping("/{rentalId}")
    public ResponseEntity<Void> returnBook(@PathVariable Long rentalId) {
        rentalService.returnBook(rentalId);
        return ResponseEntity.noContent().build();
    }

    private RentalResponse toResp(Rental r) {
        BookResponse b = BookResponse.builder().id(r.getBook().getId()).title(r.getBook().getTitle()).author(r.getBook().getAuthor()).genre(r.getBook().getGenre()).availabilityStatus(r.getBook().getAvailabilityStatus()).build();
        return RentalResponse.builder().id(r.getId()).book(b).rentedAt(r.getRentedAt()).returnDate(r.getReturnedAt()).build();
    }
}
