
import java.util.List;
import java.util.Scanner;


public class Assistant {
    private final User user;
    private final MoodTracker tracker;
    private final CalmActivity calm;
    private final QuoteProvider quotes;

    public Assistant(User user) {
        this.user = user;
        this.tracker = new MoodTracker();
        this.calm = new CalmActivity();
        this.quotes = new QuoteProvider();
    }

    public void startSession(Scanner sc) {
        Mood mood = tracker.askMood(sc, user.getName());
        System.out.print("Add an optional note (or press Enter to skip): ");
        String note = sc.nextLine();
        user.addMood(mood, note);

        System.out.println("\n💡 Suggestions for " + mood + ":");
        for (String s : calm.suggest(mood)) {
            System.out.println(" - " + s);
        }

        System.out.println("\n📜 Quote: " + quotes.randomQuote(mood));

        System.out.print("\nWould you like to do a short breathing exercise? (y/n): ");
        String ans = sc.nextLine().trim().toLowerCase();
        if (ans.startsWith("y")) {
            calm.breathingExercise();
        }
        System.out.println("Session completed.\n");
    }

    public void showMoodHistory() {
        List<String> history = user.getMoodHistory();
        if (history.isEmpty()) {
            System.out.println("No mood history yet. Start a session first.\n");
            return;
        }
        System.out.println("\n🗂️  Mood History for " + user.getName() + ":");
        for (String line : history) {
            System.out.println(" - " + line);
        }
        System.out.println();
    }
}
