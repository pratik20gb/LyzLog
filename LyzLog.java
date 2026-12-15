
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.*;

public class LyzLog {

    public static void main(String[] args)  {

        if(args.length == 0){
            System.err.println("Usage: java LyzLog <log file>");
            System.exit(1);
        }
        String logFile = args[0];
        List<String> logs;

        try{
            logs = Files.readAllLines(Path.of(logFile));
        }catch(NoSuchFileException e){
            System.err.println("File not found : " + logFile);
            System.exit(1);
            return;
        }catch(IOException e){
            System.err.println("Error reading file : " + logFile);
            System.exit(1);
            return;
        }

//        List<String> logs = Files.readAllLines(Path.of("app.log"));

            LogLevel filter = null;

        if(args.length > 1){
            try{
                filter = LogLevel.valueOf(args[1].trim().toUpperCase());
            }catch (IllegalArgumentException e){
                System.err.println("Invalid log level : " + args[1]);
                System.exit(2);
                return;
            }
        }

        Map<LogLevel, Integer> levelCounts = new EnumMap<>(LogLevel.class);

        int invalidLogs = 0;
        int matchedLogs = 0;



        for (String log : logs) {

            String[] parts = log.split("\\|",3);

            // String[] parts = log.split(java.util.regex.Pattern.quote("|"));
            if(parts.length !=3){
                System.out.println("Skipping invalid log: " + log);
                invalidLogs++;
                continue;
            }

            String time = parts[0].trim();

            String rawLevel = parts[1].trim();
            LogLevel level ;
            try{
            level= LogLevel.valueOf(rawLevel);
            }catch(IllegalArgumentException e){
                invalidLogs++;
                continue;
            }

            String message = parts[2].trim();

            if(time.isBlank() || message.isBlank() ){
                System.out.println("Skipping incomplete log: " + log);
                invalidLogs++;
                continue;
            }
            if(filter!=null && level !=filter){
                continue;
            }
            levelCounts.put(level, levelCounts.getOrDefault(level, 0) + 1);
        }
        for(int count :levelCounts.values()){
            matchedLogs += count;
        }
        System.out.println("\n=== LYZLOG REPORT ===");
        System.out.println("Total logs: " + logs.size());
        int validLogs = logs.size()-invalidLogs;
        int filteredOutLogs = validLogs-matchedLogs;
        System.out.println("Valid logs: " + validLogs);
        System.out.println("Invalid logs: " + invalidLogs);
        System.out.println("Matched logs: " +matchedLogs );
        System.out.println("Filtered out logs: " + filteredOutLogs);
        System.out.println(levelCounts);
    }
}
