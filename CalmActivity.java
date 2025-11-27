
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public class CalmActivity {

    private final Map<Mood, List<String>> suggestions = new HashMap<>();

    public CalmActivity() {
        suggestions.put(Mood.SAD, Arrays.asList(
                "Write down 3 things you are grateful for.",
                "Take a 10-minute walk in fresh air.",
                "Listen to a favorite calming song."
        ));
        suggestions.put(Mood.ANXIOUS, Arrays.asList(
                "Try 4-7-8 breathing for 1 minute.",
                "Do a quick body scan: relax shoulders, unclench jaw.",
                "Reduce caffeine and sip some water."
        ));
        suggestions.put(Mood.ANGRY, Arrays.asList(
                "Pause and count backwards from 20.",
                "Do 10 slow shoulder rolls.",
                "Step away for 5 minutes and come back."
        ));
        suggestions.put(Mood.TIRED, Arrays.asList(
                "Close eyes and do 10 deep breaths.",
                "Drink water; stretch your back and legs.",
                "Take a 15-minute power nap if possible."
        ));
        suggestions.put(Mood.HAPPY, Arrays.asList(
                "Share a positive message with a friend.",
                "Capture this moment in a journal.",
                "Do something kind for someone today."
        ));
        suggestions.put(Mood.EXCITED, Arrays.asList(
                "Channel the energy into a small task.",
                "Plan your next step for this excitement.",
                "Celebrate with a short dance break!"
        ));
        suggestions.put(Mood.OKAY, Arrays.asList(
                "Take a mindful minute: notice 3 sounds around you.",
                "Drink a glass of water.",
                "Plan one small enjoyable activity for today."
        ));
    }

    public List<String> suggest(Mood mood) {
        return new ArrayList<>(suggestions.getOrDefault(mood, Arrays.asList(
                "Take five slow breaths.",
                "Stand up and stretch for 60 seconds."
        )));
    }

    public void breathingExercise() {
        System.out.println("\n🧘 Guided 4-7-8 Breathing (one cycle):");
        System.out.println("1) Inhale quietly through the nose for 4 counts.");
        System.out.println("2) Hold the breath for 7 counts.");
        System.out.println("3) Exhale audibly through the mouth for 8 counts.");
        System.out.println("Repeat this cycle 4 times if comfortable.\n");
    }
}
