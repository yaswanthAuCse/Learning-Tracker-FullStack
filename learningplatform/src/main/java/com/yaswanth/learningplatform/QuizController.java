package com.yaswanth.learningplatform;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@CrossOrigin(origins = {
    "http://localhost:5173",
    "http://localhost:5174"
})
@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizAttemptRepository repository;

    public QuizController(QuizAttemptRepository repository) {
        this.repository = repository;
    }

    @PostMapping("/submit")
    public QuizAttempt submitQuiz(@RequestBody QuizAttempt attempt) {
        return repository.save(attempt);
    }

    @GetMapping("/progress/{userId}")
    public Map<String, Object> getProgress(@PathVariable Long userId) {

        List<QuizAttempt> attempts = repository.findByUserId(userId);

        double avg = attempts.stream()
                .mapToInt(QuizAttempt::getScore)
                .average()
                .orElse(0);

        String level;
        if (avg >= 75) level = "Advanced";
        else if (avg >= 50) level = "Intermediate";
        else level = "Beginner";

        return Map.of(
                "averageScore", avg,
                "level", level
        );
    }

    @GetMapping("/recommend/{userId}")
    public Map<String, String> recommend(@PathVariable Long userId) {

        List<QuizAttempt> attempts = repository.findByUserId(userId);

        double avg = attempts.stream()
                .mapToInt(QuizAttempt::getScore)
                .average()
                .orElse(0);

        String topic;
        String difficulty;

        if (avg >= 75) {
            topic = "System Design Intro";
            difficulty = "Increase";
        } else if (avg >= 50) {
            topic = "OOPS Advanced";
            difficulty = "Medium";
        } else {
            topic = "Java Basics";
            difficulty = "Easy";
        }

        return Map.of(
                "recommendedTopic", topic,
                "difficulty", difficulty
        );
    }
}
