package com.klu.exam.service;
import java.io.FileWriter;
import java.io.IOException;

public class CreateCSV {
    public static void main(String[] args) {

        String fileName = "questions.csv";

        try (FileWriter fw = new FileWriter(fileName)) {

            // MCQ and Short Answer Questions
            fw.write("MCQ,Q1,What is JVM?,5,2,Java|JVM|OS|JRE,JVM\n");
            fw.write("SA,Q2,Explain the OOPS concepts?,10,0,inheritance|polymorphism|encapsulation\n");
            fw.write("MCQ,Q3,Which keyword is used for inheritance in Java?,5,1,extends|implements|inherit|super,extends\n");
            fw.write("MCQ,Q4,Which component executes Java bytecode?,5,1,JRE|JDK|JVM|Compiler,JVM\n");
            fw.write("SA,Q5,What are features of Java?,8,0,platform-independent|oop|robust\n");

            System.out.println("questions.csv created successfully!");

        } catch (IOException e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}
