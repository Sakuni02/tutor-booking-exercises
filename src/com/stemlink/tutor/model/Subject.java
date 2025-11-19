package com.stemlink.tutor.model;

public final class Subject {
    private final String subjectCode;
    private final String title;
    private final int creditHours;
    private final String category; // "PROGRAMMING", "DATABASE", "WEB"

    public Subject(String subjectCode, String title, int creditHours, String category) {
        this.subjectCode = subjectCode;
        this.title = title;
        this.creditHours = creditHours;
        this.category = category;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof Subject)) return false;
        Subject s = (Subject) obj;
        return subjectCode.equals(s.subjectCode);
    }

    @Override
    public int hashCode() {
        return subjectCode.hashCode();
    }

    @Override
    public String toString() {
        return subjectCode + "-" + title + "(" + creditHours + "hrs)";
    }

    public String getSubjectCode() {
        return subjectCode;
    }

    public String getTitle() {
        return title;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public String getCategory() {
        return category;
    }
}
