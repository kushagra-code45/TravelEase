
package com.travelease.service;

import com.travelease.entity.Booking;
import com.travelease.entity.User;
import com.travelease.form.BookingForm;
import com.travelease.repository.BookingRepository;

import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public record PackageOption(
            String name,
            String duration,
            BigDecimal price,
            String priceBasis,
            String description) {
    }

    private static final Set<String> AVAILABLE_DESTINATIONS = Set.of(
        "Kashmir",
        "Manali",
        "Goa",
        "Jaipur",
        "Kerala",
        "Ladakh",
        "Shimla",
        "Darjeeling",
        "Andaman and Nicobar Islands",
        "Rishikesh"
    );

    private final Map<String, PackageOption> packages = Map.of(
        "Honeymoon Special",
        new PackageOption(
            "Honeymoon Special",
            "7-14 Days",
            new BigDecimal("2999.00"),
            "per couple",
            "A romantic holiday designed for couples."
        ),

        "Family Vacation",
        new PackageOption(
            "Family Vacation",
            "5-10 Days",
            new BigDecimal("1499.00"),
            "per adult",
            "Enjoy memorable holidays with your family."
        ),

        "Adventure Tours",
        new PackageOption(
            "Adventure Tours",
            "3-7 Days",
            new BigDecimal("899.00"),
            "per person",
            "Experience exciting outdoor adventures."
        )
    );

    public List<PackageOption> getAvailablePackages() {
        return List.of(
            packages.get("Honeymoon Special"),
            packages.get("Family Vacation"),
            packages.get("Adventure Tours")
        );
    }

    public Booking createBooking(User user, BookingForm form) {

        PackageOption selected = packages.get(form.getPackageName());

        if (selected == null) {
            throw new IllegalArgumentException(
                "Please select a valid travel package."
            );
        }

        if (form.getDestination() == null
                || !AVAILABLE_DESTINATIONS.contains(form.getDestination())) {
            throw new IllegalArgumentException(
                "Please select a valid travel destination."
            );
        }

        if (selected.name().equals("Honeymoon Special")
                && form.getTravelers() != 2) {
            throw new IllegalArgumentException(
                "Honeymoon Special is available for exactly two travellers."
            );
        }

        BigDecimal totalPrice;

        if (selected.priceBasis().equals("per couple")) {
            totalPrice = selected.price();
        } else {
            totalPrice = selected.price().multiply(
                BigDecimal.valueOf(form.getTravelers())
            );
        }

        Booking booking = new Booking();

        booking.setUser(user);
        booking.setPackageName(selected.name());
        booking.setDestination(form.getDestination());
        booking.setDuration(selected.duration());
        booking.setPackagePrice(selected.price());
        booking.setPriceBasis(selected.priceBasis());
        booking.setTravelDate(form.getTravelDate());
        booking.setTravelers(form.getTravelers());
        booking.setTotalPrice(totalPrice);
        booking.setStatus("PENDING_PAYMENT");

        return bookingRepository.save(booking);
    }
}
