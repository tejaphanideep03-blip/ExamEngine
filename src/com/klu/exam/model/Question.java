package com.klu.exam.model;

import com.klu.exam.exception.InvalidResponseFormatException;

public abstract class Question {
    protected String id;
    protected String text;
    protected double maxMarks;
    protected double negativeMarks;

    public Question(String id, String text, double maxMarks, double negativeMarks) {
        this.id = id;
        this.text = text;
        this.maxMarks = maxMarks;
        this.negativeMarks = negativeMarks;
    }

    public String getId() {
        return id;
    }

    public String getText() {
        return text;
    }

    public abstract double score(String response) throws InvalidResponseFormatException;
}
