
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class LyzLog {

    public static void main(String[] args) throws IOException {

        if(args.length == 0){
            System.err.println("Usage: java LyzLog <log file>");
            System.exit(1);
        }
        String logFile = args[0];

        List<String> logs = Files.readAllLines(Path.of(logFile));

//        List<String> logs = Files.readAllLines(Path.of("app.log"));

        String  filter = "";

        if(args.length > 1){
            filter = args[1].trim().toUpperCase();
        }

        HashMap<String, Integer> levelCounts = new HashMap<>();
        int invalidLogs = 0;
        for (String log : logs) {

            String[] parts = log.split("\\|",3);
            // String[] parts = log.split(java.util.regex.Pattern.quote("|"));
            if(parts.length !=3){
                System.out.println("Skipping invalid log: " + log);
                invalidLogs++;
                continue;
            }

            String time = parts[0].trim();

            String level = parts[1].trim();
            if (!filter.isEmpty() &&
                    !filter.equals("INFO") &&
                    !filter.equals("WARN") &&
                    !filter.equals("ERROR") &&
                    !filter.equals("DEBUG")) {

                System.out.println("Invalid filter: " + filter);
                return;
            }
            if(!filter.isEmpty() && !level.equals(filter)){
            continue;
            }

            if(!level.equals("INFO") &&  !level.equals("WARN") && !level.equals("ERROR") &&  !level.equals("DEBUG") && !level.equals("TRACE") && !level.equals("ALL")){
                System.out.println("Invalid log level: " + level);
                invalidLogs++;
                continue;
            }

            String message = parts[2].trim();

            if(time.isBlank() || message.isBlank() || level.isBlank()){
                System.out.println("Skipping incomplete log: " + log);
                invalidLogs++;
                continue;
            }
            levelCounts.put(level, levelCounts.getOrDefault(level, 0) + 1);


        }
        System.out.println("\n=== LYZLOG REPORT ===");
        System.out.println("Total logs: " + logs.size());
        int validLogs = logs.size()-invalidLogs;
        System.out.println("Valid logs: " + validLogs);
        System.out.println("Invalid logs: " + invalidLogs);
        System.out.println(levelCounts);
    }
}
