package com.stemlink.tutor.model;

import com.stemlink.tutor.util.IdGenerator;

public class Mentor {
    private final String mentortId;
    private String name;
    private final String specialization;
    private final double hourlyRate;
    private double rating = 5.0;
    private static int totalMentors = 0;

    public Mentor(String name, String specialization, double hourlyRate) {
        this.mentortId = IdGenerator.generateMentorId();
        this.name = name;
        this.specialization = specialization;
        this.hourlyRate = hourlyRate;

    }

    @Override
    public String toString() {
        return mentortId + "-" + name + "(" + specialization + ", LKR" + hourlyRate + "/hr, ⭐" + rating + ")";
    }
}
