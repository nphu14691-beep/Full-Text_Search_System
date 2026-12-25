import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;

class AnalysisText {
    private static final Set<String> STOP_WORDS = Set.of("the", "is", "at", "which", "on", "a", "an");
    // 1. Filter special characters (keep only letters and digits)
    public static boolean isChar(char c) {
        return Character.isLetterOrDigit(c);
    }
    // 2. Filter empty strings and stopwords
    public static boolean isValidWord(String str) {
        return !str.isEmpty() && !STOP_WORDS.contains(str);
    }
    // 3. Reduce English words to their root form (Stemming)
    public static String stemWord(String str) {
        if (str.length() > 4 && str.endsWith("ing")) {
            return str.substring(0, str.length() - 3);
        }
        if (str.length() > 3 && str.endsWith("ed")) {
            return str.substring(0, str.length() - 2);
        }
        if (str.length() > 3 && str.endsWith("es")) {
            return str.substring(0, str.length() - 2);
        }
        if (str.length() > 3 && str.endsWith("s") && !str.endsWith("ss")) {
            return str.substring(0, str.length() - 1);
        }
        return str;
    }
    // 4. Complete text analysis pipeline
    public Map<String, Integer> analysisText(String text) {
        Map<String, Integer> mp = new HashMap<>();
        StringBuilder wordBuilder = new StringBuilder();
        
        // Convert to lowercase and append a trailing space to process the last word
        String normalizedText = text.toLowerCase() + " ";

        for (char c : normalizedText.toCharArray()) {
            if (isChar(c)) {
                wordBuilder.append(c);
            } else {
                String word = wordBuilder.toString();
                if (isValidWord(word)) {
                    word = stemWord(word);
                    mp.put(word, mp.getOrDefault(word, 0) + 1);
                }
                wordBuilder.setLength(0); // Reset for the next word
            }
        }
        return mp;
    }
}
public class Text_Analysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder fullText = new StringBuilder();
        System.out.println("=== TEXT ANALYSIS SYSTEM ===");
        System.out.println("1. Paste the file content or text below.");
        System.out.println("2. Press Enter, type END on a new line, and press Enter to run.\n");
        System.out.println(">>>> Paste your text here:");
        // Read multiple lines until "END" is entered
        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.trim().equals("END")) {
                break;
            }
            fullText.append(line).append(" ");
        }
        // Output Text
        AnalysisText analyzer = new AnalysisText();
        Map<String, Integer> result = analyzer.analysisText(fullText.toString());
        System.out.println("\n=== ANALYSIS RESULTS (" + result.size() + " keywords) ===");
        if (result.isEmpty()) {
            System.out.println("No valid keywords found.");
        } else {
            for (Map.Entry<String, Integer> entry : result.entrySet()) {
                System.out.printf("- %-15s : %d times\n", entry.getKey(), entry.getValue());
            }
        }
        sc.close();
    }
}
