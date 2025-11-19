package com.stemlink.tutor.util;

public class FeeCalculator {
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
