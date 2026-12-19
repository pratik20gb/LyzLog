
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.*;

public class LyzLog {

    public static void main(String[] args)  {

        if (args.length == 0 || args.length > 2) {
            System.err.println("Usage: java LyzLog <log file> [level]");
            System.exit(2);
            return;
        }

        String logFile = args[0];
//        List<String> logs;

//        try{
//            logs = Files.readAllLines(Path.of(logFile));
//        }catch(NoSuchFileException e){
//            System.err.println("File not found : " + logFile);
//            System.exit(1);
//            return;
//        }catch(IOException e){
//            System.err.println("Error reading file : " + logFile);
//            System.exit(1);
//            return;
//        }


//        List<String> logs = Files.readAllLines(Path.of("app.log"));

        LogLevel filter = null;

        if(args.length > 1){
            try{
                filter = LogLevel.valueOf(args[1].trim().toUpperCase(Locale.ROOT));
            }catch (IllegalArgumentException e){
                System.err.println("Invalid log level : " + args[1]);
                System.exit(2);
                return;
            }
        }
        LogAnalyzer analyzer = new LogAnalyzer(filter);

        try (BufferedReader reader = Files.newBufferedReader(Path.of(logFile))) {

            String line;

            while ((line = reader.readLine()) != null) {
                analyzer.process(line);
            }

        } catch (NoSuchFileException e) {
            System.err.println("File not found: " + logFile);
            System.exit(1);
            return;
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
            return;
        }

//        LogAnalyzer analyzer = new LogAnalyzer(filter);
//
//        for(String log : logs){
//            analyzer.process(log);
//        }

        LogReport.print(analyzer);
    }
}
