
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;


public class User {
    private final String name;
    private final List<String> moodHistory = new ArrayList<>();
    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public User(String name) {
        this.name = name == null ? "Guest" : name.trim();
    }

    public String getName() {
        return name;
    }

    public void addMood(Mood mood, String note) {
        String ts = LocalDateTime.now().format(FMT);
        String line = ts + " — " + mood + (note == null || note.trim().isEmpty() ? "" : (" — " + note.trim()));
        moodHistory.add(line);
    }

    public List<String> getMoodHistory() {
        return new ArrayList<>(moodHistory);
    }
}
