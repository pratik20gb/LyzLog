public class LogReport {

    public static void print(LogAnalyzer analyzer) {
        System.out.println("\n=== LYZLOG REPORT ===");
        System.out.println("Total logs: " + analyzer.getTotalLogs());
        System.out.println("Valid logs: " + analyzer.getValidLogs());
        System.out.println("Invalid logs: " + analyzer.getInvalidLogs());
        System.out.println("Matched logs: " + analyzer.getMatchedLogs());
        System.out.println("Filtered out: " + analyzer.getFilteredOutLogs());
        System.out.println(analyzer.getLevelCounts());
    }
}