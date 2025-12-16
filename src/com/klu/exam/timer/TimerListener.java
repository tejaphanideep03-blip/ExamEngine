package com.klu.exam.timer;

public interface TimerListener {

    // Called every second (or interval)
    void onTick(int remainingSeconds);
}