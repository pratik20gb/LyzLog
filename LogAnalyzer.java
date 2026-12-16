import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

public class LogAnalyzer {
    private final Map<LogLevel,Integer> levelCounts = new EnumMap<>(LogLevel.class);
    private int invalidLogs = 0;
    private final LogLevel filter;
    private int totalLogs = 0;

    public LogAnalyzer(LogLevel filter) {
        this.filter = filter;
    }

    public void process(String log){
        totalLogs++;
        LogEntry entry = LogParser.parse(log);
        if(entry==null){
            invalidLogs++;
            return;
        }
        LogLevel level = entry.getLevel();
        if(filter!=null && level !=filter){
            return;
        }
        levelCounts.put(level, levelCounts.getOrDefault(level, 0) + 1);
    }
    public int getTotalLogs(){
        return totalLogs;
    }
    public int getInvalidLogs(){
        return invalidLogs;
    }
    public int getValidLogs(){
        return totalLogs-invalidLogs;
    }

    public int getMatchedLogs(){
        int matchedLogs = 0;
        for(int count: levelCounts.values()){
            matchedLogs += count;
        }
        return matchedLogs;
    }
    public int getFilteredOutLogs(){
        return getValidLogs()-getMatchedLogs();
    }
    public Map<LogLevel,Integer> getLevelCounts(){
        return Collections.unmodifiableMap(levelCounts);
    }


}
