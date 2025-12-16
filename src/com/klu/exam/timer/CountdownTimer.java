package com.klu.exam.timer;
import java.util.ArrayList;
import java.util.List;
public class CountdownTimer implements TimerService, Runnable {

    private long endTime;
    private boolean expired = false;
    private final List<TimerListener> listeners = new ArrayList<>();

    // Register listener (Observer Pattern)
    public void addListener(TimerListener listener) {
        listeners.add(listener);
    }

    @Override
    public void start(int minutes) {
        endTime = System.currentTimeMillis() + minutes * 60 * 1000;
        new Thread(this).start();
    }

    @Override
    public boolean isExpired() {
        return expired;
    }

    @Override
    public int getRemainingSeconds() {
        long diff = endTime - System.currentTimeMillis();
        return (int) Math.max(diff / 1000, 0);
    }

    @Override
    public void run() {
        while (!expired) {

            int remaining = getRemainingSeconds();

            // Notify all listeners
            for (TimerListener l : listeners) {
                l.onTick(remaining);
            }

            if (remaining <= 0) {
                expired = true;
                break;
            }

            try {
                Thread.sleep(1000); 
            } catch (InterruptedException e) {
                break;
            }
        }
    }
}