
package com.travelease.form;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;
import java.time.LocalDate;

public class BookingForm {

    @NotBlank(message = "Please select a travel package.")
    private String packageName;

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
