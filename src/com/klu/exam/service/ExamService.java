package com.klu.exam.service;

import java.io.*;
import java.util.*;

import com.klu.exam.model.*;
import com.klu.exam.timer.CountdownTimer;
import com.klu.exam.exception.InvalidResponseFormatException;

public class ExamService {

    private List<Question> questions = new ArrayList<>();
    private Map<String, String> studentAnswers = new LinkedHashMap<>();
    private Scanner sc = new Scanner(System.in);
    private boolean examCompleted = false;

    // 🔒 Fixed exam duration
    private static final int EXAM_TIME_MINUTES = 1;

    /* =========================
       LOAD QUESTIONS FROM CSV
       ========================= */
    public void loadQuestions() {

        questions.clear();

        try (BufferedReader br = new BufferedReader(new FileReader("questions.csv"))) {

            String line;
            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                if (d[0].equalsIgnoreCase("MCQ")) {

                    List<String> options = Arrays.asList(d[5].split("\\|"));

                    questions.add(new MCQ(
                            d[1], d[2],
                            Double.parseDouble(d[3]),
                            Double.parseDouble(d[4]),
                            options,
                            d[6]
                    ));

                } else if (d[0].equalsIgnoreCase("SA")) {

                    List<String> keywords = Arrays.asList(d[5].split("\\|"));

                    questions.add(new ShortAnswer(
                            d[1], d[2],
                            Double.parseDouble(d[3]),
                            Double.parseDouble(d[4]),
                            keywords
                    ));
                }
            }

            System.out.println("✅ Questions loaded successfully");

        } catch (IOException e) {
            System.out.println("❌ Error reading questions.csv");
        }
    }

    /* =========================
       START EXAM WITH TIMER
       ========================= */
    public void startExam() {

        examCompleted = false;
        boolean userExited = false;
        studentAnswers.clear();

        CountdownTimer timer = new CountdownTimer();
        timer.addListener(sec -> {}); // silent timer

        System.out.println("⏱ Exam Time: " + EXAM_TIME_MINUTES + " minute(s)");
        System.out.println("👉 Type EXIT anytime to submit and leave the exam");

        timer.start(EXAM_TIME_MINUTES);

        double totalScore = 0;

        for (Question q : questions) {

            if (timer.isExpired()) {
                System.out.println("\n⛔ Time is up! Exam auto-submitted.");
                break;
            }

            try {

                if (q instanceof MCQ mcq) {

                    // ✅ MCQ prints question ONLY here
                    mcq.display();
                    System.out.print("Enter option number (or EXIT): ");
                    String ans = sc.nextLine();

                    if (ans.equalsIgnoreCase("EXIT")) {
                        System.out.println("\n🚪 You exited the exam.");
                        break;
                    }

                    studentAnswers.put(q.getId(), ans);
                    totalScore += mcq.score(ans);
                }

                else if (q instanceof ShortAnswer sa) {

                    // ✅ Short Answer prints question ONLY here
                    System.out.println("\n" + sa.getText());
                    System.out.print("Enter your answer (or EXIT): ");
                    String ans = sc.nextLine();

                    if (ans.equalsIgnoreCase("EXIT")) {
                        System.out.println("\n🚪 You exited the exam.");
                        break;
                    }

                    studentAnswers.put(q.getId(), ans);
                    totalScore += sa.score(ans);
                }

            } catch (InvalidResponseFormatException e) {

                System.out.println("❌ " + e.getMessage());
                System.out.println("Answer not evaluated.");

            } catch (Exception e) {

                System.out.println("❌ Error: " + e.getMessage());
            }

            System.out.println("----------------------------");
        }

        saveAnswersToCSV();
        examCompleted = true;

        totalScore = Math.round(totalScore * 100.0) / 100.0;

        System.out.println("\n✅ Exam Submitted");
        System.out.println("🎯 Final Score = " + totalScore);
    }

    /* =========================
       SAVE ANSWERS TO CSV
       ========================= */
    private void saveAnswersToCSV() {

        try (PrintWriter pw = new PrintWriter(new FileWriter("answers.csv"))) {

            pw.println("QID,STUDENT_ANSWER");

            for (Map.Entry<String, String> e : studentAnswers.entrySet()) {
                pw.println(e.getKey() + "," + e.getValue());
            }

            System.out.println("💾 Answers saved to answers.csv");

        } catch (IOException e) {
            System.out.println("❌ Failed to save answers.csv");
        }
    }

    /* =========================
       VIEW QUESTIONS
       ========================= */
    public void viewQuestions() {

        try (BufferedReader br = new BufferedReader(new FileReader("questions.csv"))) {

            System.out.println("\n----- QUESTIONS -----");
            String line;

            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                System.out.println(d[1] + ": " + d[2]);
            }

        } catch (IOException e) {
            System.out.println("❌ Unable to read questions.csv");
        }
    }

    /* =========================
       VIEW STUDENT ANSWERS
       ========================= */
    public void viewAnswers() {

        try (BufferedReader br = new BufferedReader(new FileReader("answers.csv"))) {

            System.out.println("\n----- STUDENT ANSWERS -----");
            String line;

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("❌ answers.csv not found. Take exam first.");
        }
    }

    /* =========================
       VIEW CORRECT ANSWERS
       ========================= */
    public void viewCorrectAnswers() {

        if (!examCompleted) {
            System.out.println("⛔ Complete the exam before viewing answers.");
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader("questions.csv"))) {

            System.out.println("\n----- CORRECT ANSWERS -----");
            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                System.out.println(d[1] + ": " + d[2]);

                if (d[0].equalsIgnoreCase("MCQ")) {
                    System.out.println("Correct Answer: " + d[6]);
                } else {
                    System.out.println("Keywords: " + d[5]);
                }

                System.out.println("--------------------------");
            }

        } catch (IOException e) {
            System.out.println("❌ Unable to read questions.csv");
        }
    }
}
