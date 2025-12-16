package com.klu.exam.io;
import java.io.*;
public class ScoreWriter {
    public static void write(String file, double score) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            pw.println("Final Score," + score);
        } catch (IOException e) {
            System.out.println("Score write failed");
        }
    }
}
