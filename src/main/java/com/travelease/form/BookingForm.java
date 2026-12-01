
package com.travelease.form;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

public class BookingForm {

    @NotBlank(message = "Please select a travel package.")
    private String packageName;

    @NotBlank(message = "Please select a destination.")
    @Pattern(
        regexp = "Kashmir|Manali|Goa|Jaipur|Kerala|Ladakh|Shimla|Darjeeling|Andaman and Nicobar Islands|Rishikesh",
        message = "Please select a valid destination."
    )
    private String destination;

    @NotNull(message = "Please select your travel date.")
    @FutureOrPresent(message = "Travel date cannot be in the past.")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate travelDate;

    @Min(value = 1, message = "At least one traveller is required.")
    @Max(value = 10, message = "Maximum 10 travellers are allowed.")
    private int travelers = 1;

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public LocalDate getTravelDate() {
        return travelDate;
    }

    public void setTravelDate(LocalDate travelDate) {
        this.travelDate = travelDate;
    }

    public int getTravelers() {
        return travelers;
    }

    public void setTravelers(int travelers) {
        this.travelers = travelers;
    }
}
