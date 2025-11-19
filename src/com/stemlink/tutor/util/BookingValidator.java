package com.stemlink.tutor.util;

import com.stemlink.tutor.constants.PlatformConstants;

import java.time.LocalDateTime;

public class BookingValidator {
    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now()) && bookingTime.isBefore(LocalDateTime.now().plusDays(PlatformConstants.MAX_ADVANCE_BOOKING_DAYS));
    }

    public static boolean isValidDuration(int hours) {
        return hours >= PlatformConstants.MIN_BOOKING_HOURS && hours <= PlatformConstants.MAX_BOOKING_HOURS;
    }

}
