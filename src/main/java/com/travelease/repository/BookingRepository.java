
package com.travelease.repository;

import com.travelease.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByUser_IdOrderByCreatedAtDesc(Long userId);

    Optional<Booking> findByIdAndUser_Id(Long id, Long userId);
}
