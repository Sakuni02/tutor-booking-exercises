package com.stemlink.tutor;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


final class Booking {
    public static int bookingCounter = 1;

    private final String bookingId;
    private final String studentId;
    private final String mentorId;
    private final String subject;
    private final LocalDateTime scheduledTime;
    private final int durationHours;
    private final LocalDateTime createdAt;
    private final String status;

    public Booking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int durationHours) {
        this.studentId = studentId;
        this.mentorId = mentorId;
        this.subject = subject;
        this.scheduledTime = scheduledTime;
        this.durationHours = durationHours;

        this.createdAt = LocalDateTime.now();
        this.bookingId = String.format("BK-%03d", bookingCounter++);
        this.status = "PENDING";
    }

    public String getBookingDetails() {
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return "Booking ID: " + bookingId + "\n" +
                "Student: " + studentId + " | Mentor: " + mentorId + "\n" +
                "Subject: " + subject + "\n" +
                "Scheduled: " + scheduledTime.format(dtf) + "\n" +
                "Duration: " + durationHours + " hours\n" +
                "Status: " + status + "\n" +
                "Created: " + createdAt.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public String getBookingId() {
        return bookingId;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getMentorId() {
        return mentorId;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public int getDurationHours() {
        return durationHours;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public String getStatus() {
        return status;
    }
}


public class Exercise3 {

    public static void main(String[] args) {

        Booking booking1 = new Booking(
                "STU-001",
                "MEN-005",
                "Core Java OOP",
                LocalDateTime.of(2025, 11, 20, 14, 0),
                2
        );

        System.out.println("Original Booking:");
        System.out.println(booking1.getBookingDetails());


        Booking booking2 = new Booking(
                booking1.getStudentId(),
                booking1.getMentorId(),
                booking1.getSubject(),
                LocalDateTime.of(2025, 11, 21, 14, 0), // Changed date
                3 // Changed duration
        );

        System.out.println("\n'Modified' Booking (new object):");
        System.out.println(booking2.getBookingDetails());

        // Demonstrate immutability
        System.out.println("\nAre they the same object? " + (booking1 == booking2));
        System.out.println("Original booking unchanged? " +
                (booking1.getDurationHours() == 2));
    }
}
