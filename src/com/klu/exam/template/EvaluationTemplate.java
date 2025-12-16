package com.klu.exam.template;
import java.util.*;
import com.klu.exam.model.Question;

public abstract class EvaluationTemplate {

    public final double evaluate(List<Question> qs, Map<String, String> answers) {
        loadKey();
        return compute(qs, answers);
    }

    protected abstract void loadKey();
    protected abstract double compute(List<Question> qs, Map<String, String> answers);
}
