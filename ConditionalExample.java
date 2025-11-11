import java.util.Scanner;
public class ConditionalExample {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take input from user
        System.out.print("Enter your score (0–100): ");
        int score = sc.nextInt();

        // ===== if statement =====
        if (score == 100) {
            System.out.println("Perfect score! 🎯");
        }

        // ===== if-else statement =====
        if (score >= 50) {
            System.out.println("You passed the exam.");
        } else {
            System.out.println("You failed the exam.");
        }

        // ===== else-if ladder =====
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }

        // ===== switch statement =====
        System.out.print("\nEnter a number (1–3): ");
        int num = sc.nextInt();

        switch (num) {
            case 1:
                System.out.println("You selected ONE");
                break;
            case 2:
                System.out.println("You selected TWO");
                break;
            case 3:
                System.out.println("You selected THREE");
                break;
            default:
                System.out.println("Invalid choice!");
        }

        sc.close();
    }
}
