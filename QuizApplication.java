
import java.util.Scanner;
import java.util.concurrent.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class QuizApplication {

    public static void main(String[] args) throws Exception {

        String[] questions = {
            "1. Which language is used for Android development?",
            "2. What is the brain of a computer?",
            "3. Which data structure uses FIFO?",
            "4. What does CPU stand for?",
            "5. Which one is an operating system?"
        };

        String[][] options = {
            {"A. HTML", "B. Java", "C. CSS", "D. SQL"},
            {"A. RAM", "B. Hard Disk", "C. CPU", "D. Mouse"},
            {"A. Stack", "B. Queue", "C. Tree", "D. Array"},
            {"A. Central Processing Unit", "B. Computer Personal Unit",
             "C. Central Program Utility", "D. Control Processing Unit"},
            {"A. Python", "B. Windows", "C. Java", "D. HTML"}
        };

        char[] answers = {'B', 'C', 'B', 'A', 'B'};
        int score = 0;
        int correct = 0;
        int incorrect = 0;
        int timeLimit = 15;

        BufferedReader reader =
            new BufferedReader(new InputStreamReader(System.in));

        BlockingQueue<String> inputQueue =
            new LinkedBlockingQueue<>();

        Thread inputThread = new Thread(() -> {
            try {
                String line;
                while ((line = reader.readLine()) != null) {
                    inputQueue.put(line);
                }
            } catch (Exception e) {
                // Input ended
            }
        });

        inputThread.setDaemon(true);
        inputThread.start();

        System.out.println("===== JAVA QUIZ APPLICATION =====");
        System.out.println("You have 15 seconds for each question.");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");

            String userAnswer =
                inputQueue.poll(timeLimit, TimeUnit.SECONDS);

            if (userAnswer == null) {
                System.out.println("\nTime's up!");
                incorrect++;
            } else if (userAnswer.trim().equalsIgnoreCase(
                    String.valueOf(answers[i]))) {

                System.out.println("Correct Answer!");
                score += 1;
                correct++;

            } else {
                System.out.println("Wrong Answer!");
                System.out.println(
                    "Correct option: " + answers[i]);
                incorrect++;
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + correct);
        System.out.println("Incorrect Answers: " + incorrect);
        System.out.println("Final Score: " + score + "/5");

        System.out.println("\nThank you for playing!");

    }
}
