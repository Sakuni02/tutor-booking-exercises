package com.stemlink.tutor.model;

import java.util.ArrayList;
import java.util.List;

public class MentorSchedule {
    private String mentorId;
    private List<String> availableSlots = new ArrayList<>();

    public MentorSchedule(String mentorId) {
        this.mentorId = mentorId;
    }

    public void addSlot(String slot) {
        availableSlots.add(slot);
    }

    public List<String> getAvailableSlots() {
        return availableSlots;
    }

    public static boolean hasConflict(String requestedSlot, List<String> mentorSlots) {
        return !mentorSlots.contains(requestedSlot);
    }

}
