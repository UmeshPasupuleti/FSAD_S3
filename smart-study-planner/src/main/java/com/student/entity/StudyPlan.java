package com.student.entity;

import jakarta.persistence.*;

@Entity
public class StudyPlan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subject;
    private String difficulty;
    private int hours;
    private boolean completed;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // ✅ GETTERS

    public String getSubject() {
        return subject;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public int getHours() {
        return hours;
    }

    public boolean isCompleted() {
        return completed;
    }

    // (Optional but recommended)
    public Long getId() {
        return id;
    }

    public User getUser() {
        return user;
    }

    // ✅ SETTERS

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public void setHours(int hours) {
        this.hours = hours;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setUser(User user) {
        this.user = user;
    }
}