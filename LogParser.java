public class LogParser {
    public static LogEntry parse(String log) {
        String[] parts = log.split("\\|",3);
        if (parts.length != 3) {
            return null;
        }
        String time =  parts[0].trim();
        String rawLevel = parts[1].trim();
        String message = parts[2].trim();
        if(time.isBlank() || message.isBlank()) {
            return null;
        }
        LogLevel level;
        try{
            level = LogLevel.valueOf(rawLevel);

        }catch(IllegalArgumentException e){
            return null;
        }
        return new LogEntry(time,level,message);
    }
}
