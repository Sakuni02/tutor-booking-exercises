package com.stemlink.tutor;

import com.stemlink.tutor.model.*;
import com.stemlink.tutor.model.Booking;
import com.stemlink.tutor.model.Student;
import com.stemlink.tutor.util.DiscountCalculator;
import com.stemlink.tutor.util.FeeCalculator;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    // Store created objects (in-memory)
    private static final List<Student> students = new ArrayList<>();
    private static final List<Mentor> mentors = new ArrayList<>();
    private static final List<Subject> subjects = new ArrayList<>();
    private static final List<Booking> bookings = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   STEM Link Tutor Booking System     ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // 1. Initialize platform with subjects
        initializeSubjects();

        // 2. Register students and mentors
        registerUsers();

        // 3. Create bookings
        createBookings();

        // 4. Display system statistics
        displayStatistics();

        // Challenge 1: Mentor Availability System
        MentorSchedule schedule = new MentorSchedule("MEN-001");
        schedule.addSlot("2025-11-20 10:00");
        schedule.addSlot("2025-11-20 11:00");

        String requested = "2025-11-21 10:00";

        if (MentorSchedule.hasConflict(requested, schedule.getAvailableSlots())) {
            System.out.println("Booking allowed");
        } else {
            System.out.println("Slot not available");
        }

        System.out.println();

        // Challenge 2: Enum for Booking Status
        BookingStatus current = BookingStatus.PENDING;
        if (current.canTransitionTo(BookingStatus.CONFIRMED)) {
            current = BookingStatus.CONFIRMED;
        }

        System.out.println();

        // Challenge 3: Discount System
        double price = 5000;
        boolean firstTime = true;
        int hours = 4;
        int previousBooking = 6;
        double finalPrice = DiscountCalculator.applyDiscount(price, firstTime, hours, previousBooking);
        System.out.println("Final Price: " + finalPrice);
    }

    private static void initializeSubjects() {
        System.out.println("📚 Initializing subjects...");
        subjects.add(new Subject("JAVA-01", "Core Java OOP", 40, "PROGRAMMING"));
        subjects.add(new Subject("SPR-01", "Spring Boot Basics", 32, "PROGRAMMING"));
        subjects.add(new Subject("DB-01", "Database Design", 24, "DATABASE"));
        subjects.add(new Subject("REACT-01", "React Fundamentals", 36, "WEB"));
        subjects.add(new Subject("DSA-01", "Data Structures", 48, "PROGRAMMING"));

        for (Subject s : subjects) {
            System.out.println("  ✅ Added: " + s);
        }
    }

    private static void registerUsers() {
        System.out.println("\n👥 Registering users...");
        //students
        students.add(new Student("Alice Johnson", "alice@mail.com"));
        students.add(new Student("Bob Smith", "bob@mail.com"));
        students.add(new Student("Carol White", "carol@mail.com"));

        for (Student s : students) {
            System.out.println("  👨‍🎓 Student registered: " + s);
        }

        // Mentors
        mentors.add(new Mentor("Dr. Sarah Ahmed", "Java", 2000));
        mentors.add(new Mentor("Prof. John Doe", "Spring Boot", 2500));
        mentors.add(new Mentor("Ms. Emily Chen", "React", 1800));

        for (Mentor m : mentors) {
            System.out.println("  👨‍🏫 Mentor registered: " + m);
        }

    }

    private static void createBookings() {
        System.out.println("\n📅 Creating bookings...");
        attemptBooking("STU-001", "MEN-001", "Core Java OOP", LocalDateTime.now().plusDays(1).withHour(14), 2);
        attemptBooking("STU-002", "MEN-002", "Spring Boot Basics", LocalDateTime.now().plusDays(2).withHour(10), 3);
        attemptBooking("STU-001", "MEN-003", "React Fundamentals", LocalDateTime.now().plusDays(4).withHour(16), 5);  // invalid
    }

    private static void displayStatistics() {
        System.out.println("\n📊 System Statistics");
        System.out.println("═══════════════════════════════════════");

        double totalRevenue = 0;
        double totalDuration = 0;

        for (Booking b : bookings) {
            double base = FeeCalculator.calculateBaseFee("STANDARD", b.getDurationHours());
            double platformFee = FeeCalculator.calculatePlatformFee(base);
            totalRevenue += (base + platformFee);
            totalDuration += b.getDurationHours();

        }

        System.out.println(" Total Students: " + students.size());
        System.out.println(" Total Mentors: " + mentors.size());
        System.out.println(" Total Subjects: " + subjects.size());
        System.out.println(" Total Bookings: " + bookings.size());
        System.out.printf("  Total Revenue: LKR %.2f%n", totalRevenue);
        System.out.printf("  Average Duration: %.1f hours%n",
                bookings.isEmpty() ? 0 : totalDuration / bookings.size());
    }

    // Helper method to create and validate a booking
    private static void attemptBooking(String studentId, String mentorId, String subject, LocalDateTime scheduledTime, int duration) {
        System.out.println("\n  Attempting booking:");
        System.out.println("    Student: " + studentId);
        System.out.println("    Mentor: " + mentorId);
        System.out.println("    Subject: " + subject);
        System.out.println("    Time: " + scheduledTime);
        System.out.println("    Duration: " + duration + " hours");

        // Validate
        if (!BookingValidator.isValidBookingTime(scheduledTime)) {
            System.out.println("    ❌ Invalid booking time (must be in future)");
            return;
        }

        if (!BookingValidator.isValidDuration(duration)) {
            System.out.println("    ❌ Invalid duration (must be 1-4 hours)");
            return;
        }

        // Create booking
        Booking booking = new Booking(studentId, mentorId, subject, scheduledTime, duration);
        bookings.add(booking);

        // Calculate fees
        double baseFee = FeeCalculator.calculateBaseFee("STANDARD", duration);
        double platformFee = FeeCalculator.calculatePlatformFee(baseFee);
        double total = baseFee + platformFee;

        System.out.println("    ✅ Booking created: " + booking.getBookingId());
        System.out.println("    💰 Fees - Base: LKR " + baseFee +
                " | Platform: LKR " + platformFee +
                " | Total: LKR " + total);
    }
}

