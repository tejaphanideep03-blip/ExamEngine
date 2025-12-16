package com.klu.exam.model;

import java.util.List;
import com.klu.exam.exception.InvalidResponseFormatException;

public class ShortAnswer extends Question {

    private List<String> keywords;

    public ShortAnswer(String id, String text, double maxMarks,
                       double negativeMarks, List<String> keywords) {
        super(id, text, maxMarks, negativeMarks);
        this.keywords = keywords;
    }

    @Override
    public double score(String response) throws InvalidResponseFormatException {

        if (response == null || response.trim().isEmpty()) {
            throw new InvalidResponseFormatException(
                "Short Answer cannot be empty!"
            );
        }

        if (response.trim().matches("\\d+")) {
            throw new InvalidResponseFormatException(
                "Invalid format! Numbers-only answers are not allowed."
            );
        }

        if (keywords == null || keywords.isEmpty()) {
            return 0;
        }

        int count = 0;

        for (String k : keywords) {
            if (response.toLowerCase().contains(k.toLowerCase())) {
                count++;
            }
        }
        return (maxMarks * count) / keywords.size();
    }
}
