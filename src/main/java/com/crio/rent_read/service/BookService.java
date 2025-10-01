package com.crio.rent_read.service;

import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import com.crio.rent_read.dto.book.BookRequest;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.repository.BookRepository;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private static final Logger log = LoggerFactory.getLogger(BookService.class);

    public BookService(BookRepository bookRepository) { this.bookRepository = bookRepository; }

    @Transactional
    public Book create(BookRequest req) {
        Book b = Book.builder()
                .title(req.getTitle())
                .author(req.getAuthor())
                .genre(req.getGenre())
                .availabilityStatus(req.getAvailabilityStatus() == null ? AvailabilityStatus.AVAILABLE : req.getAvailabilityStatus())
                .build();
        Book saved = bookRepository.save(b);
        log.info("Created book {}", saved.getTitle());
        return saved;
    }

    @Transactional
    public Book update(Long id, BookRequest req) {
        Book b = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        b.setTitle(req.getTitle());
        b.setAuthor(req.getAuthor());
        b.setGenre(req.getGenre());
        if (req.getAvailabilityStatus() != null) b.setAvailabilityStatus(req.getAvailabilityStatus());
        Book saved = bookRepository.save(b);
        log.info("Updated book {}", saved.getId());
        return saved;
    }

    @Transactional
    public void delete(Long id) {
        Book b = bookRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Book not found"));
        bookRepository.delete(b);
        log.info("Deleted book {}", id);
    }

    public List<Book> listAll() { return bookRepository.findAll(); }
}
