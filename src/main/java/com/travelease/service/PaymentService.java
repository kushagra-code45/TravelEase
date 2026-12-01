
package com.travelease.service;

import com.travelease.entity.Booking;
import com.travelease.entity.Payment;
import com.travelease.entity.User;
import com.travelease.repository.BookingRepository;
import com.travelease.repository.PaymentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.Set;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    private static final Set<String> ALLOWED_METHODS = Set.of(
            "Demo Card",
            "UPI Demo",
            "Net Banking Demo"
    );

    public PaymentService(
            PaymentRepository paymentRepository,
            BookingRepository bookingRepository) {

        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Payment makePayment(
            Long bookingId,
            User user,
            String paymentMethod) {

        if (!ALLOWED_METHODS.contains(paymentMethod)) {
            throw new IllegalArgumentException(
                    "Please select a valid payment method."
            );
        }

        Booking booking = bookingRepository
                .findByIdAndUser_Id(bookingId, user.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Booking not found."
                ));

        if (!"PENDING_PAYMENT".equals(booking.getStatus())) {
            throw new IllegalArgumentException(
                    "This booking is not awaiting payment."
            );
        }

        if (paymentRepository.findByBooking_Id(bookingId).isPresent()) {
            throw new IllegalArgumentException(
                    "Payment has already been recorded for this booking."
            );
        }

        Payment payment = new Payment();

        payment.setBooking(booking);
        payment.setAmount(booking.getTotalPrice());
        payment.setPaymentMethod(paymentMethod);
        payment.setPaymentStatus("SUCCESS");
        payment.setTransactionReference(
                "TE-" + UUID.randomUUID()
                        .toString()
                        .substring(0, 12)
                        .toUpperCase()
        );

        booking.setStatus("CONFIRMED");

        paymentRepository.save(payment);
        bookingRepository.save(booking);

        return payment;
    }
}
