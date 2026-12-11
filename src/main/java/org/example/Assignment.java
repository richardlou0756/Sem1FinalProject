package org.example;

import lombok.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Getter
@Setter
@EqualsAndHashCode
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    List<Integer> scores;
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("%d", nextId++);
        this.assignmentName = assignmentName;
        this.weight = weight;
        this.scores = new ArrayList<>();
    }

    /**
     * calculates the average score of an assignment
     * @return the average score of the assignment
     */
    public double calcAssignmentAvg() {
        int sum = 0;
        int count = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum = sum + score;
                count++;
            }
        }
        if (count == 0) {
            return 0;
        }
        return (double) sum / count;
    }

    /**
     * generates random scores for all students in an assignment based on a few rules
     */
    public void generateRandomScore() {
        Random rand = new Random();
        for (int i = 0; i < scores.size(); i++) {
            int num = rand.nextInt(11);
            int score;
            if (num == 0) {
                score = rand.nextInt(60);
            } else if (num <= 2) {
                score = rand.nextInt(60, 70);
            } else if (num <= 4) {
                score = rand.nextInt(70, 80);
            } else if (num <= 8) {
                score = rand.nextInt(80, 90);
            } else {
                score = rand.nextInt(90, 101);
            }
            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment ID: " + assignmentId
                + ", Name: " + assignmentName
                + ", Weight: " + weight;
    }
}
