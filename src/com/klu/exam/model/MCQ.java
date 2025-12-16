package com.klu.exam.model;

import java.util.List;
import com.klu.exam.exception.InvalidResponseFormatException;

public class MCQ extends Question {

    private List<String> options;
    private String correctAnswer;

    public MCQ(String id, String text, double maxMarks, double negativeMarks,
               List<String> options, String correctAnswer) {
        super(id, text, maxMarks, negativeMarks);
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public void display() {
        System.out.println(text);
        for (int i = 0; i < options.size(); i++) {
            System.out.println((i + 1) + ". " + options.get(i));
        }
    }

    @Override
    public double score(String response) throws InvalidResponseFormatException {

        int choice;
        try {
            choice = Integer.parseInt(response.trim());
        } catch (Exception e) {
            throw new InvalidResponseFormatException("Enter option number only");
        }

        if (choice < 1 || choice > options.size()) {
            throw new InvalidResponseFormatException("Invalid option number");
        }

        String selected = options.get(choice - 1);

        return selected.equalsIgnoreCase(correctAnswer)
                ? maxMarks
                : -negativeMarks;
    }
}
