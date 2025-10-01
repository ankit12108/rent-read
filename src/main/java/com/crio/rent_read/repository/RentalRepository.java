package com.crio.rent_read.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import com.crio.rent_read.entity.Rental;

public interface RentalRepository extends JpaRepository<Rental, Long> {
    long countByUserIdAndReturnedAtIsNull(Long userId);
    List<Rental> findByUserIdAndReturnedAtIsNull(Long userId);
}
