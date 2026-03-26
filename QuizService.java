import java.util.List;
import java.util.Scanner;

public class QuizService {

    public static void startQuiz() {

        List<Question> questions = QuestionDAO.getQuestions();

        Scanner sc = new Scanner(System.in);

        int score = 0;

        for (Question q : questions) {

            System.out.println("\n" + q.question);

            System.out.println("1. " + q.option1);
            System.out.println("2. " + q.option2);
            System.out.println("3. " + q.option3);
            System.out.println("4. " + q.option4);

            System.out.print("Enter Answer: ");

            int ans = sc.nextInt();

            if (ans == q.answer) {
                score++;
            }
        }

        System.out.println("\n===== QUIZ FINISHED =====");
        System.out.println("Your Score: " + score + "/" + questions.size());
    }
}