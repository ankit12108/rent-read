package com.crio.rent_read.service;

import org.slf4j.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.entity.Book;
import com.crio.rent_read.entity.Rental;
import com.crio.rent_read.entity.User;
import com.crio.rent_read.exception.BadRequestException;
import com.crio.rent_read.exception.ResourceNotFoundException;
import com.crio.rent_read.repository.BookRepository;
import com.crio.rent_read.repository.RentalRepository;
import com.crio.rent_read.repository.UserRepository;

@Service
public class RentalService {
    private final RentalRepository rentalRepository;
    private final UserRepository userRepository;
    private final BookRepository bookRepository;
    private static final Logger log = LoggerFactory.getLogger(RentalService.class);

    public RentalService(RentalRepository rentalRepository, UserRepository userRepository, BookRepository bookRepository) {
        this.rentalRepository = rentalRepository; this.userRepository = userRepository; this.bookRepository = bookRepository;
    }

    @Transactional
    public Rental rentBook(Long userId, Long bookId) {
        User user = (User) userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        long active = rentalRepository.countByUserIdAndReturnedAtIsNull(userId);
        if (active >= 2) throw new BadRequestException("User has already reached maximum book rental limit!");

        Book book = bookRepository.findById(bookId).orElseThrow(() -> new ResourceNotFoundException("Book not found"));

        if (book.getAvailabilityStatus() == null || book.getAvailabilityStatus().name().equals("NOT_AVAILABLE")) {
            throw new BadRequestException("Book not available");
        }

        book.setAvailabilityStatus(AvailabilityStatus.NOT_AVAILABLE);
        bookRepository.save(book);

        Rental r = Rental.builder().user(user).book(book).rentedAt(LocalDateTime.now()).build();
        Rental saved = rentalRepository.save(r);
        log.info("User {} rented book {}", userId, bookId);
        return saved;
    }

    public List<Rental> getActiveRentals(Long userId) {
        userRepository.findById(userId).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        return rentalRepository.findByUserIdAndReturnedAtIsNull(userId);
    }

    @Transactional
    public void returnBook(Long rentalId) {
        Rental r = rentalRepository.findById(rentalId).orElseThrow(() -> new ResourceNotFoundException("Rental not found"));
        if (!r.isActive()) throw new BadRequestException("Rental already closed");
        r.setReturnedAt(LocalDateTime.now());
        Book b = r.getBook();
        b.setAvailabilityStatus(AvailabilityStatus.AVAILABLE);
        bookRepository.save(b);
        rentalRepository.save(r);
        log.info("Rental {} returned", rentalId);
    }
}
