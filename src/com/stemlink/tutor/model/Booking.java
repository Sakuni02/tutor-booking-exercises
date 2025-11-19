package com.stemlink.tutor.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Booking {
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
