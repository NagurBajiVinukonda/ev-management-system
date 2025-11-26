package com.ev_centers.project.entity;

public class ForgotPasswordRequest {
    private String username;
    private String answer; // Optional, used for security question.

    // Getters and setters
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getAnswer() {
        return answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }
}

