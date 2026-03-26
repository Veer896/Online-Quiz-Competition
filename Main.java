import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== QUIZ COMPETITION SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {

                System.out.print("Enter Username: ");
                String username = sc.next();

                System.out.print("Enter Password: ");
                String password = sc.next();

                if (UserDAO.register(username, password)) {
                    System.out.println("Registration Successful");
                } else {
                    System.out.println("Registration Failed");
                }

            }

            else if (choice == 2) {

                System.out.print("Enter Username: ");
                String username = sc.next();

                System.out.print("Enter Password: ");
                String password = sc.next();

                if (UserDAO.login(username, password)) {

                    System.out.println("Login Successful");
                    QuizService.startQuiz();

                } else {
                    System.out.println("Invalid Username or Password");
                }

            }

            else {
                System.out.println("Program Closed");
                break;
            }
        }
    }
}