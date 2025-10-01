package com.crio.rent_read.controller;


import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;
import com.crio.rent_read.dto.book.BookRequest;
import com.crio.rent_read.dto.book.BookResponse;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.service.BookService;

@RestController
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;
    public BookController(BookService bookService) { this.bookService = bookService; }

    @GetMapping
    public ResponseEntity<List<BookResponse>> listAll() {
        List<BookResponse> res = bookService.listAll().stream().map(b ->
                BookResponse.builder().id(b.getId()).title(b.getTitle()).author(b.getAuthor()).genre(b.getGenre()).availabilityStatus(b.getAvailabilityStatus()).build()
        ).collect(Collectors.toList());
        return ResponseEntity.ok(res);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public ResponseEntity<BookResponse> create(@Valid @RequestBody BookRequest req) {
        Book b = bookService.create(req);
        BookResponse r = BookResponse.builder().id(b.getId()).title(b.getTitle()).author(b.getAuthor()).genre(b.getGenre()).availabilityStatus(b.getAvailabilityStatus()).build();
        return ResponseEntity.status(HttpStatus.CREATED).body(r);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ResponseEntity<BookResponse> update(@PathVariable Long id, @Valid @RequestBody BookRequest req) {
        Book b = bookService.update(id, req);
        BookResponse r = BookResponse.builder().id(b.getId()).title(b.getTitle()).author(b.getAuthor()).genre(b.getGenre()).availabilityStatus(b.getAvailabilityStatus()).build();
        return ResponseEntity.ok(r);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
