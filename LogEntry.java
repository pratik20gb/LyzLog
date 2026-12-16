public class LogEntry {
    private final String time;
    private final LogLevel level;
    private final String message;

    public String getTime() {
        return time;
    }

    public LogLevel getLevel() {
        return level;
    }

    public String getMessage() {
        return message;
    }

    public LogEntry(String time, LogLevel level, String message) {
        this.time = time;
        this.level = level;
        this.message = message;
    }
}
