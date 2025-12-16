package com.klu.exam.timer;

public interface TimerService {

    // Start timer for given minutes
    void start(int minutes);

    // Check whether time is over
    boolean isExpired();

    // Get remaining time in seconds
    int getRemainingSeconds();
}