
/**
 * Normalized set of moods supported by the app.
 */
public enum Mood {
    HAPPY, SAD, ANXIOUS, ANGRY, TIRED, EXCITED, OKAY;

    public static Mood fromString(String input) {
        if (input == null) return null;
        String v = input.trim().toLowerCase();
        switch (v) {
            case "happy": return HAPPY;
            case "sad": return SAD;
            case "anxious": return ANXIOUS;
            case "angry": return ANGRY;
            case "tired": return TIRED;
            case "excited": return EXCITED;
            case "okay":
            case "ok":
            case "fine": return OKAY;
            default: return null;
        }
    }

    @Override
    public String toString() {
        String s = super.toString().toLowerCase();
        return s.substring(0,1).toUpperCase() + s.substring(1);
    }
}
