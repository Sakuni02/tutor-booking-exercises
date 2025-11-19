package com.stemlink.tutor.util;

public class DiscountCalculator {
    private static final double FIRST_TIME_DISCOUNT = 0.20;
    private static final double BULK_BOOKING_DISCOUNT = 0.10;
    private static final int BULK_HOURS_THRESHOLD = 3;

    public static double applyDiscount(double price, boolean isFirstTime, int hours, int previousBooking) {
        double finalPrice = price;
        if (isFirstTime) {
            finalPrice -= finalPrice * FIRST_TIME_DISCOUNT;
        }

        if (hours >= BULK_HOURS_THRESHOLD) {
            finalPrice -= finalPrice * BULK_HOURS_THRESHOLD;
        }

        // Loyalty rule: every 5 bookings = 5% discount
        int loyaltySteps = previousBooking / 5;
        double loyaltyDiscount = loyaltySteps * 0.05;
        if (loyaltyDiscount > 0) {
            finalPrice -= finalPrice * loyaltyDiscount;
        }
        return finalPrice;

    }
}
