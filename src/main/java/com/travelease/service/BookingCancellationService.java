
package com.travelease.service;

import com.travelease.entity.Booking;
import com.travelease.entity.User;
import com.travelease.repository.BookingRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
public class BookingCancellationService {

    private final BookingRepository bookingRepository;

    public BookingCancellationService(
            BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public void cancelBooking(Long bookingId, User user) {

        Booking booking = bookingRepository
                .findByIdAndUser_Id(bookingId, user.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Booking not found."
                ));

        if ("CANCELLED".equals(booking.getStatus())) {
            throw new IllegalArgumentException(
                    "This booking has already been cancelled."
            );
        }

        if (!"PENDING_PAYMENT".equals(booking.getStatus())
                && !"CONFIRMED".equals(booking.getStatus())) {

            throw new IllegalArgumentException(
                    "This booking cannot be cancelled."
            );
        }

        if (booking.getTravelDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException(
                    "Past travel bookings cannot be cancelled."
            );
        }

        booking.setStatus("CANCELLED");

        bookingRepository.save(booking);
    }
}
