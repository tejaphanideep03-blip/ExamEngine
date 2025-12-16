package com.klu.exam.strategy;

import com.klu.exam.model.Question;

public interface ScoringPolicy {
    double score(Question q, String response);
}
