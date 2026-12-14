import java.io.*; 
import java.util.ArrayList;
import java.util.Locale;
 
public class GradeAnalyzer {

    // Reset for each file so writeReport can include the number of bad lines.
    private static int invalidLines = 0;
 
    public static void main(String[] args) {
        // Step 1: read scores from file
        ArrayList<Integer> scores = readScores("scores.txt");

        // Step 2: calculate statistics
        double avg = calculateAverage(scores);

        int highest = Integer.MIN_VALUE;
        int lowest = Integer.MAX_VALUE;

        for (int score : scores) {
            if (score > highest) {
                highest = score;
            }

            if (score < lowest) {
                lowest = score;
            }
        }

        // Step 3: write and print report
        writeReport(scores, avg, highest, lowest, "report.txt");
    }
 
    // Returns a list of valid scores read from the file
    public static ArrayList<Integer> readScores(String filename) {
       ArrayList<Integer> scores = new ArrayList<>();
        invalidLines = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            int lineNumber = 0;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                int score;
                try {
                    score = Integer.parseInt(line);
                } catch (NumberFormatException e) {
                    invalidLines++;
                    System.err.println("Warning: line " + lineNumber
                            + " is not an integer ('" + line + "'). Skipping.");
                    continue;
                }

                if (score < 0 || score > 100) {
                    invalidLines++;
                    System.err.println("Warning: line " + lineNumber
                            + " is outside 0-100 (" + score + "). Skipping.");
                    continue;
                }
                scores.add(score);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return scores;
    }

 
    // Returns the average of a list of scores, or 0.0 if the list is empty
    public static double calculateAverage(ArrayList<Integer> scores) {
       if (scores.isEmpty()) {
            return 0.0;
        }
        double total = 0.0;
        for (int score : scores) {
            total += score;
        }
        return total / scores.size();
    }


 
    // Writes and prints the report
    public static void writeReport(ArrayList<Integer> scores,
                                   double avg, int high, int low,
                                   String outputFile) {
        // count each valid score in exactly one grade band.
        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countF = 0;
        for (int score : scores) {
            if (score >= 90) {
                countA++;
            } else if (score >= 80) {
                countB++;
            } else if (score >= 70) {
                countC++;
            } else if (score >= 60) {
                countD++;
            } else {
                countF++;
            }
        }

        // Build the report once for both destinations.
        ArrayList<String> lines = new ArrayList<>();
        lines.add("=== Grade Analysis Report ===");
        lines.add(String.format("%-23s %5d", "Total scores processed:", scores.size()));
        lines.add(String.format("%-23s %5d", "Invalid lines skipped:", invalidLines));
        lines.add("");
        if (scores.isEmpty()) {
            lines.add("No valid scores found.");
        } else {
            lines.add(String.format(Locale.US, "%-22s %6.2f", "Average score:", avg));
            lines.add(String.format("%-23s %5d", "Highest score:", high));
            lines.add(String.format("%-23s %5d", "Lowest score:", low));
        }
        lines.add("");
        lines.add("Grade distribution:");
        lines.add(String.format("%-23s %5d", "  A (90-100):", countA));
        lines.add(String.format("%-23s %5d", "  B (80-89):", countB));
        lines.add(String.format("%-23s %5d", "  C (70-79):", countC));
        lines.add(String.format("%-23s %5d", "  D (60-69):", countD));
        lines.add(String.format("%-23s %5d", "  F (below 60):", countF));

        for (String line : lines) {
            System.out.println(line);
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
            for (String line : lines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Could not write " + outputFile + ": " + e.getMessage());
        }
    }
}
