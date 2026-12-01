
package com.travelease;

import com.travelease.entity.Booking;
import com.travelease.entity.Payment;
import com.travelease.entity.User;
import com.travelease.repository.BookingRepository;
import com.travelease.repository.PaymentRepository;
import com.travelease.repository.UserRepository;
import com.travelease.service.PaymentService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaymentController {

    private final PaymentService paymentService;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public PaymentController(
            PaymentService paymentService,
            BookingRepository bookingRepository,
            PaymentRepository paymentRepository,
            UserRepository userRepository) {

        this.paymentService = paymentService;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    // Display payment page
    @GetMapping("/payment/{bookingId}")
    public String showPaymentPage(
            @PathVariable Long bookingId,
            Authentication authentication,
            Model model) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Booking booking = bookingRepository
                .findByIdAndUser_Id(bookingId, user.getId())
                .orElseThrow();

        if (!"PENDING_PAYMENT".equals(booking.getStatus())) {
            return "redirect:/booking/confirmation/" + bookingId;
        }

        model.addAttribute("booking", booking);

        return "payment";
    }

    // Process simulated payment
    @PostMapping("/payment/{bookingId}")
    public String processPayment(
            @PathVariable Long bookingId,
            @RequestParam String paymentMethod,
            Authentication authentication,
            Model model) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        try {

            Payment payment = paymentService.makePayment(
                    bookingId,
                    user,
                    paymentMethod
            );

            return "redirect:/payment/success/" + payment.getId();

        } catch (IllegalArgumentException e) {

            Booking booking = bookingRepository
                    .findByIdAndUser_Id(bookingId, user.getId())
                    .orElseThrow();

            model.addAttribute("booking", booking);
            model.addAttribute("paymentError", e.getMessage());

            return "payment";
        }
    }

    // Open receipt directly from My Bookings
    @GetMapping("/payment/booking/{bookingId}/receipt")
    public String bookingReceipt(
            @PathVariable Long bookingId,
            Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        bookingRepository
                .findByIdAndUser_Id(bookingId, user.getId())
                .orElseThrow();

        Payment payment = paymentRepository
                .findByBooking_Id(bookingId)
                .orElseThrow();

        return "redirect:/payment/success/" + payment.getId();
    }

    // Display payment receipt
    @GetMapping("/payment/success/{paymentId}")
    public String paymentSuccess(
            @PathVariable Long paymentId,
            Authentication authentication,
            Model model) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Payment payment = paymentRepository
                .findById(paymentId)
                .orElseThrow();

        if (!payment.getBooking().getUser().getId()
                .equals(user.getId())) {

            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.NOT_FOUND
            );
        }

        model.addAttribute("payment", payment);

        return "payment-success";
    }
}
