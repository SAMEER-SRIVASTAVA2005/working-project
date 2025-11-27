
import java.util.HashMap;
import java.util.Map;
import java.util.Random;



public class QuoteProvider {
    private static final Random RND = new Random();

    private static final String[] GENERIC = {
            "You are stronger than you think.",
            "Small steps add up to big changes.",
            "Be kind to yourself today.",
            "This feeling is temporary. You’ve got this."
    };

    private static final Map<Mood, String[]> BY_MOOD = new HashMap<>();
    static {
        BY_MOOD.put(Mood.SAD, new String[] {
                "Every storm runs out of rain.",
                "It’s okay to feel. Healing takes time."
        });
        BY_MOOD.put(Mood.ANXIOUS, new String[] {
                "Focus on what you can control, release what you can’t.",
                "Breathe. One moment at a time."
        });
        BY_MOOD.put(Mood.ANGRY, new String[] {
                "Respond with patience, not impulse.",
                "You are bigger than this moment."
        });
        BY_MOOD.put(Mood.TIRED, new String[] {
                "Rest is productive.",
                "Recharge and come back stronger."
        });
        BY_MOOD.put(Mood.HAPPY, new String[] {
                "Savor this feeling.",
                "Share your light."
        });
        BY_MOOD.put(Mood.EXCITED, new String[] {
                "Ride the wave and make it count!",
                "Turn energy into action."
        });
        BY_MOOD.put(Mood.OKAY, new String[] {
                "Steady is powerful.",
                "Keep going, you’re doing fine."
        });
    }

    public String randomQuote(Mood mood) {
        String[] set = BY_MOOD.getOrDefault(mood, GENERIC);
        return set[RND.nextInt(set.length)];
    }
}
