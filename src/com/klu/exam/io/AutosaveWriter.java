package com.klu.exam.io;
import java.io.*;
import java.util.Map;
public class AutosaveWriter {
    public static void save(String file, Map<String, String> answers) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (var e : answers.entrySet()) {
                pw.println(e.getKey() + "," + e.getValue());
            }
        } catch (IOException e) {
            System.out.println("Autosave failed");
        }
    }
}
