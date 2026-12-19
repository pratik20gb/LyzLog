public class LogReport {

    public static void print(LogAnalyzer analyzer) {
        System.out.println("\n  LYZLOG / ANALYSIS REPORT");
        System.out.println("  --------------------------------");

        System.out.printf("  %-20s %,10d%n", "Total logs", analyzer.getTotalLogs());
        System.out.printf("  %-20s %,10d%n", "Valid logs", analyzer.getValidLogs());
        System.out.printf("  %-20s %,10d%n", "Invalid logs", analyzer.getInvalidLogs());
        System.out.printf("  %-20s %,10d%n", "Matched logs", analyzer.getMatchedLogs());
        System.out.printf("  %-20s %,10d%n", "Filtered out", analyzer.getFilteredOutLogs());

        System.out.println("\n  LEVEL DISTRIBUTION");
        System.out.println("  --------------------------------");

        for (var entry : analyzer.getLevelCounts().entrySet()) {
            System.out.printf("  %-20s %,10d%n", entry.getKey(), entry.getValue());
        }

        System.out.println("  --------------------------------");
        System.out.println("  Analysis complete.\n");
    }
}