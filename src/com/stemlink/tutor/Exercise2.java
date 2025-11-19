package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class BookingValidator {

    // Validates if booking time is in the future
    public static boolean isValidBookingTime(LocalDateTime bookingTime) {
        return bookingTime.isAfter(LocalDateTime.now());
    }

    // Validates if duration is between 1 - 4 hours
    public static boolean isValidDuration(int hours) {
        return hours >= 1 && hours <= 4;
    }

    // Validates if time slot doesn't overlap with existing booking
    public static boolean isSlotAvailable(LocalDateTime newStart, LocalDateTime newEnd, LocalDateTime existingStart, LocalDateTime existingEnd) {
        boolean overlaps = newStart.isBefore(existingStart) && newEnd.isAfter(existingEnd);
        return !overlaps;
    }
}

class FeeCalculator {
    // Constants
    private static final double STANDARD_RATE = 1500.0;
    private static final double URGENT_RATE = 2500.0;
    private static final double GROUP_RATE = 1200.0;
    private static final double PLATFORM_FEE_PERCENTAGE = 0.15;

    // Calculates base fee based on booking type
    public static double calculateBaseFee(String bookingType, int hours) {

        double rate;

        if (bookingType.equals("STANDARD")) {
            rate = STANDARD_RATE;
        } else if (bookingType.equals("URGENT")) {
            rate = URGENT_RATE;

        } else if (bookingType.equals("GROUP")) {
            rate = GROUP_RATE;
        } else if (bookingType.equals("PLATFORM")) {
            rate = PLATFORM_FEE_PERCENTAGE;
        } else {
            throw new IllegalArgumentException("Unknown booking type");
        }

        return rate * hours;

    }

    // Calculates platform fee (15% of base fee)
    public static double calculatePlatformFee(double baseFee) {
        return baseFee * PLATFORM_FEE_PERCENTAGE;
    }

    // Calculates total (base + platform fee)
    public static double calculateTotal(String bookingType, int hours) {
        double base = calculateBaseFee(bookingType, hours);
        double platformFee = calculatePlatformFee(base);

        return base + platformFee;
    }
}

class DateTimeFormatterUtil {

    // Formats to: "2025-11-16 14:30"
    public static String formatDateTime(LocalDateTime dateTime){
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return dateTime.format(formatter);
    }

    // Formats to: "November 16, 2025"
    public static String formatDateLong(LocalDateTime dateTime){
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        return dateTime.format(formatter);
    }

    // Formats to: "2:30 PM"
    public static String formatTime(LocalDateTime dateTime){
        DateTimeFormatter formatter=DateTimeFormatter.ofPattern("h:mm a");
        return dateTime.format(formatter);
    }
}


public class Exercise2 {
    public static void main(String[] args) {
        // Test BookingValidator
        System.out.println("=== Testing BookingValidator ===");
        LocalDateTime futureTime = LocalDateTime.now().plusDays(2);
        System.out.println("Future time valid? " +
                BookingValidator.isValidBookingTime(futureTime));
        System.out.println("3 hours valid? " +
                BookingValidator.isValidDuration(3));
        System.out.println("5 hours valid? " +
                BookingValidator.isValidDuration(5));

        // Test FeeCalculator
        System.out.println("\n=== Testing FeeCalculator ===");
        System.out.println("Standard 2h: LKR " +
                FeeCalculator.calculateTotal("STANDARD", 2));
        System.out.println("Urgent 3h: LKR " +
                FeeCalculator.calculateTotal("URGENT", 3));

        // Test DateTimeFormatterUtil
        System.out.println("\n=== Testing DateTimeFormatter ===");
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Standard: " +
                DateTimeFormatterUtil.formatDateTime(now));
        System.out.println("Long: " +
                DateTimeFormatterUtil.formatDateLong(now));
        System.out.println("Time: " +
                DateTimeFormatterUtil.formatTime(now));
    }
}
