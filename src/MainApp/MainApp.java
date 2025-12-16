package MainApp;

import java.util.Scanner;
import com.klu.exam.service.ExamService;

public class MainApp {

    public static void main(String[] args) {

        ExamService service = new ExamService();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== UNIVERSITY TIMED EXAM ENGINE =====\n");
            System.out.println("1. Load Questions");
            System.out.println("2. Start Exam (With Timer)");
            System.out.println("3. View Questions");	
            System.out.println("4. View Student Answers");
            System.out.println("5. View Correct Answers");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1 -> service.loadQuestions();

                case 2 -> {
                    System.out.println("\n⏱ Exam started with fixed time...");
                    service.startExam();   // ✅ NO USER INPUT
                }

                case 3 -> service.viewQuestions();
                case 4 -> service.viewAnswers();
                case 5 -> service.viewCorrectAnswers();

                case 6 -> {
                    System.out.println("Thank you! Exiting Exam Engine.");
                    sc.close();
                    System.exit(0);
                }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}
