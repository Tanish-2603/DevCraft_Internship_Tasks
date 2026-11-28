import java.util.Scanner;

class Question {
    String question;
    String[] options;
    int correctAnswer;

    Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }
}

public class Quiz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question(
                "Which language is used for Android development?",
                new String[]{"C", "Java", "HTML", "SQL"},
                1
            ),

            new Question(
                "Which keyword is used to create a class in Java?",
                new String[]{"class", "Class", "create", "new"},
                0
            ),

            new Question(
                "Which collection stores elements dynamically?",
                new String[]{"Array", "ArrayList", "int", "String"},
                1
            ),

            new Question(
                "Which method is the starting point of a Java program?",
                new String[]{"start()", "run()", "main()", "begin()"},
                2
            )
        };

        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            Question q = questions[i];

            System.out.println("\nQuestion " + (i + 1) + ": " + q.question);

            for (int j = 0; j < q.options.length; j++) {
                System.out.println((j + 1) + ". " + q.options[j]);
            }

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice - 1 == q.correctAnswer) {
                score++;
            }
        }

        System.out.println("\n--- Quiz Result ---");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.length - score));
        System.out.println("Score: " + score + "/" + questions.length);

        double percentage = (score * 100.0) / questions.length;
        System.out.println("Percentage: " + percentage + "%");

        sc.close();
    }
}