package com.crio.rent_read.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import com.crio.rent_read.entity.AvailabilityStatus;
import com.crio.rent_read.entity.Book;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByAvailabilityStatus(AvailabilityStatus status);
}
