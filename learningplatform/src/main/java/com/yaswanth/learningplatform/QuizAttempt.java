package com.yaswanth.learningplatform;

import jakarta.persistence.*;

@Entity
public class QuizAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private String topic;
    private int score;

    public QuizAttempt() {}

    public QuizAttempt(Long userId, String topic, int score) {
        this.userId = userId;
        this.topic = topic;
        this.score = score;
    }

    public Long getId() { return id; }
    public Long getUserId() { return userId; }
    public String getTopic() { return topic; }
    public int getScore() { return score; }

    public void setUserId(Long userId) { this.userId = userId; }
    public void setTopic(String topic) { this.topic = topic; }
    public void setScore(int score) { this.score = score; }
}
