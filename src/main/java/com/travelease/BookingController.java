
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

    // @GetMapping("/booking")
    // public String showBooking(
    //         @RequestParam(name = "package", required = false)
    //         String packageName,
    //         @ModelAttribute("bookingForm") BookingForm bookingForm,
    //         Model model) {

    //     System.out.println("========== BOOKING CONTROLLER CALLED ==========");

    //     if (packageName != null && !packageName.isBlank()) {
    //         bookingForm.setPackageName(packageName);
    //     }

    //     model.addAttribute(
    //         "packages",
    //         bookingService.getAvailablePackages()
    //     );

    //     return "booking";
    // }

    @GetMapping("/booking")
    public String showBooking(
        @RequestParam(name = "package", required = false) String packageName,
        @ModelAttribute("bookingForm") BookingForm bookingForm,
        Model model) {

    System.out.println("STEP 1: Controller reached");

    if (packageName != null && !packageName.isBlank()) {
        bookingForm.setPackageName(packageName);
    }

    System.out.println("STEP 2: Loading packages");

    model.addAttribute(
        "packages",
        bookingService.getAvailablePackages()
    );

    System.out.println("STEP 3: Packages loaded: "
        + bookingService.getAvailablePackages().size());

    System.out.println("STEP 4: Returning booking template");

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

    // @GetMapping("/booking/confirmation/{id}")
    // public String bookingConfirmation(
    //         @PathVariable Long id,
    //         Authentication authentication,
    //         Model model) {

    //     User user = userRepository
    //         .findByEmail(authentication.getName())
    //         .orElseThrow();

    //     Booking booking = bookingRepository
    //         .findByIdAndUser_Id(id, user.getId())
    //         .orElseThrow();

    //     model.addAttribute("booking", booking);

    //     return "booking-confirmation";
    // }
    @GetMapping("/booking/confirmation/{id}")
    public String bookingConfirmation(
            @PathVariable Long id,
            Authentication authentication,
            Model model) {

        System.out.println("CONFIRMATION STEP 1: Controller reached");

        User user = userRepository.findByEmail(authentication.getName()).orElseThrow();

        System.out.println("CONFIRMATION STEP 2: User found");

        Booking booking = bookingRepository
                .findByIdAndUser_Id(id, user.getId())
                .orElseThrow();

        System.out.println("CONFIRMATION STEP 3: Booking found: " + booking.getId());

        model.addAttribute("booking", booking);

        System.out.println("CONFIRMATION STEP 4: Returning confirmation template");

        return "booking-confirmation";
    }
}
