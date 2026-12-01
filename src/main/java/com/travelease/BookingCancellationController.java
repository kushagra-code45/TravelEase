
package com.travelease;

import com.travelease.entity.User;
import com.travelease.repository.UserRepository;
import com.travelease.service.BookingCancellationService;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class BookingCancellationController {

    private final BookingCancellationService cancellationService;
    private final UserRepository userRepository;

    public BookingCancellationController(
            BookingCancellationService cancellationService,
            UserRepository userRepository) {

        this.cancellationService = cancellationService;
        this.userRepository = userRepository;
    }

    @PostMapping("/booking/{id}/cancel")
    public String cancelBooking(
            @PathVariable Long id,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow();

        try {

            cancellationService.cancelBooking(id, user);

            redirectAttributes.addFlashAttribute(
                    "cancellationSuccess",
                    "Your booking has been cancelled successfully."
            );

        } catch (IllegalArgumentException e) {

            redirectAttributes.addFlashAttribute(
                    "cancellationError",
                    e.getMessage()
            );
        }

        return "redirect:/my-bookings";
    }
}
