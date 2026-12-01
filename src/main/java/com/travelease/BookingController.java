
package com.travelease;

import com.travelease.entity.Booking;
import com.travelease.entity.User;
import com.travelease.form.BookingForm;
import com.travelease.repository.BookingRepository;
import com.travelease.repository.UserRepository;
import com.travelease.service.BookingService;

import jakarta.validation.Valid;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookingController {

    private final BookingService bookingService;
    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;

    public BookingController(
            BookingService bookingService,
            BookingRepository bookingRepository,
            UserRepository userRepository) {

        this.bookingService = bookingService;
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
    }

    @GetMapping("/booking")
    public String showBooking(
            @RequestParam(name = "package", required = false)
            String packageName,

            @RequestParam(name = "destination", required = false)
            String destination,

            @ModelAttribute("bookingForm")
            BookingForm bookingForm,

            Model model) {

        if (packageName != null && !packageName.isBlank()) {
            bookingForm.setPackageName(packageName);
        }

        if (destination != null && !destination.isBlank()) {
            bookingForm.setDestination(destination);
        }

        model.addAttribute(
                "packages",
                bookingService.getAvailablePackages()
        );

        return "booking";
    }

    @PostMapping("/booking")
    public String createBooking(
            @Valid @ModelAttribute("bookingForm")
            BookingForm bookingForm,
            BindingResult result,
            Authentication authentication,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute(
                    "packages",
                    bookingService.getAvailablePackages()
            );
            return "booking";
        }

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        try {
            Booking booking = bookingService.createBooking(
                    user,
                    bookingForm
            );

            return "redirect:/booking/confirmation/"
                    + booking.getId();

        } catch (IllegalArgumentException e) {

            result.rejectValue(
                    "packageName",
                    "invalid.package",
                    e.getMessage()
            );

            model.addAttribute(
                    "packages",
                    bookingService.getAvailablePackages()
            );

            return "booking";
        }
    }

    // My Bookings page
    @GetMapping("/my-bookings")
    public String myBookings(
            Authentication authentication,
            Model model) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        model.addAttribute(
                "bookings",
                bookingRepository
                        .findAllByUser_IdOrderByCreatedAtDesc(
                                user.getId()
                        )
        );

        return "my-bookings";
    }

    @GetMapping("/booking/confirmation/{id}")
    public String bookingConfirmation(
            @PathVariable Long id,
            Authentication authentication,
            Model model) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        Booking booking = bookingRepository
                .findByIdAndUser_Id(id, user.getId())
                .orElseThrow();

        model.addAttribute("booking", booking);

        return "booking-confirmation";
    }
}

