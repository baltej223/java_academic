import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Q2 {
    private static final String DEFAULT_LOG_FILE = "application.log";
    private static final String DEFAULT_FILTERED_FILE = "filtered_logs.txt";
    private static final String DEFAULT_REPORT_FILE = "log_report.txt";

    private static void createSampleLog(String fileName) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            writer.write("2026-10-27 09:00:00 INFO Application started");
            writer.newLine();
            writer.write("2026-10-27 09:05:12 WARNING Disk space is running low");
            writer.newLine();
            writer.write("2026-10-27 09:10:45 INFO User logged in");
            writer.newLine();
            writer.write("2026-10-27 09:15:30 ERROR Database connection failed");
            writer.newLine();
            writer.write("2026-10-27 09:20:00 INFO Retry completed successfully");
            writer.newLine();
        }
    }

    private static LogSummary analyzeLog(String inputFile, String filteredFile)
            throws IOException {
        int totalEntries = 0;
        int errorEntries = 0;
        int warningEntries = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile));
             BufferedWriter writer =
                     new BufferedWriter(new FileWriter(filteredFile))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                totalEntries++;
                boolean containsError = line.contains("ERROR");
                boolean containsWarning = line.contains("WARNING");

                if (containsError) {
                    errorEntries++;
                }
                if (containsWarning) {
                    warningEntries++;
                }

                if (containsError || containsWarning) {
                    writer.write(line);
                    writer.newLine();
                }
            }
        }

        return new LogSummary(totalEntries, errorEntries, warningEntries);
    }

    private static void writeReport(String reportFile, String inputFile,
                                    String filteredFile, LogSummary summary)
            throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reportFile))) {
            writer.write("Log Analysis Report");
            writer.newLine();
            writer.write("==================");
            writer.newLine();
            writer.write("Input file: " + inputFile);
            writer.newLine();
            writer.write("Total log entries: " + summary.totalEntries);
            writer.newLine();
            writer.write("ERROR entries: " + summary.errorEntries);
            writer.newLine();
            writer.write("WARNING entries: " + summary.warningEntries);
            writer.newLine();
            writer.write("Filtered entries saved to: " + filteredFile);
            writer.newLine();
        }
    }

    public static void main(String[] args) {
        String inputFile = args.length > 0 ? args[0] : DEFAULT_LOG_FILE;
        String filteredFile = args.length > 1 ? args[1] : DEFAULT_FILTERED_FILE;
        String reportFile = args.length > 2 ? args[2] : DEFAULT_REPORT_FILE;

        try {
            if (args.length == 0) {
                createSampleLog(inputFile);
            }

            LogSummary summary = analyzeLog(inputFile, filteredFile);
            writeReport(reportFile, inputFile, filteredFile, summary);

            System.out.println("Log analysis completed.");
            System.out.println("Total log entries: " + summary.totalEntries);
            System.out.println("ERROR entries: " + summary.errorEntries);
            System.out.println("WARNING entries: " + summary.warningEntries);
            System.out.println("Filtered entries saved to: " + filteredFile);
            System.out.println("Report saved to: " + reportFile);
        } catch (IOException exception) {
            System.err.println("Log analysis failed: " + exception.getMessage());
        }
    }

    private static class LogSummary {
        private final int totalEntries;
        private final int errorEntries;
        private final int warningEntries;

        LogSummary(int totalEntries, int errorEntries, int warningEntries) {
            this.totalEntries = totalEntries;
            this.errorEntries = errorEntries;
            this.warningEntries = warningEntries;
        }
    }
}
