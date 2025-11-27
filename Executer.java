
import java.util.Scanner;


public class Executer {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Hi, what is your name?");
            System.out.print("Name: ");
            String name = sc.nextLine().trim();
            if (name.isEmpty()) name = "Guest";

            User user = new User(name);
            Assistant assistant = new Assistant(user);

            while (true) {
                System.out.println("\n*** Check-in Menu ***");
                System.out.println("1. Start a session");
                System.out.println("2. Show mood history");
                System.out.println("3. Exit");
                System.out.print("Choose an option (1-3): ");
                String choice = sc.nextLine().trim();

                switch (choice) {
                    case "1":
                        assistant.startSession(sc);
                        break;
                    case "2":
                        assistant.showMoodHistory();
                        break;
                    case "3":
                        System.out.println("Take care, " + user.getName() + ". Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please pick 1, 2, or 3.");
                }
            }
        }
    }
}
