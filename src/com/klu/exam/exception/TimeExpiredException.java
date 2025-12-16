package com.klu.exam.exception;

public class TimeExpiredException extends Exception {
    @Override
    public String toString() {
        return "Time Expired: You cannot continue the exam.";
    }
}
