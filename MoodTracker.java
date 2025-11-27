
import java.util.Scanner;



public class MoodTracker {

    public Mood askMood(Scanner sc, String userName) {
        while (true) {
            System.out.println("Hi " + userName + ", how are you feeling today?");
            System.out.println("Options: Happy, Sad, Anxious, Angry, Tired, Excited, Okay");
            System.out.print("Your mood: ");
            String moodStr = sc.nextLine();
            Mood mood = Mood.fromString(moodStr);
            if (mood != null) {
                return mood;
            }
            System.out.println("⚠️  Sorry, I didn't recognize that mood. Please choose from the list.\n");
        }
    }
}
