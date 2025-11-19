package com.stemlink.tutor.model;

public enum BookingStatus {
    PENDING, CONFIRMED, CANCELLED, COMPLETED;

    public boolean canTransitionTo(BookingStatus newStatus) {
        switch (this) {
            case PENDING:
                return newStatus == CONFIRMED || newStatus == CANCELLED;
            case CONFIRMED:
                return newStatus == COMPLETED || newStatus == CANCELLED;

            case CANCELLED:
                return false;
            case COMPLETED:
                return true;
            default:
                return false;

        }
    }
}
