
package com.studentmanagement.model;

import lombok.Getter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@ToString
public class Assignment {

    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    public double calcAssignmentAvg() {
        double total = 0;
        int count = 0;

        for (Integer score : scores) {
            if (score != null) {
                total += score;
                count++;
            }
        }

        if (count == 0) {
            return 0;
        }

        return total / count;
    }

    public void generateRandomScores() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int probability = random.nextInt(11);

            int score;

            if (probability == 0) {
                score = random.nextInt(60);
            } else if (probability <= 2) {
                score = 60 + random.nextInt(10);
            } else if (probability <= 4) {
                score = 70 + random.nextInt(10);
            } else if (probability <= 8) {
                score = 80 + random.nextInt(10);
            } else {
                score = 90 + random.nextInt(11);
            }

            scores.set(i, score);
        }
    }
}
