package com.klu.exam.strategy;

import com.klu.exam.model.Question;

public class DefaultScoringPolicy implements ScoringPolicy {
    public double score(Question q, String response) {
        try {
            return q.score(response);
        } catch (Exception e) {
            return 0;
        }
    }
}
