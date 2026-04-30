import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class NLPUtils {
    // Basic list of stop words to ignore in queries
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
        "a", "an", "the", "is", "are", "am", "was", "were", "to", "in", "on", "at", 
        "of", "for", "with", "about", "as", "by", "this", "that", "it", "my", "your"
    ));

    // Normalize text: lower case and remove punctuation
    public static String normalize(String text) {
        if (text == null) return "";
        return text.toLowerCase().replaceAll("[^a-z0-9\\s]", "").trim();
    }

    // Tokenize text into words, removing stop words
    public static List<String> tokenize(String text) {
        String normalized = normalize(text);
        String[] words = normalized.split("\\s+");
        List<String> tokens = new ArrayList<>();
        for (String word : words) {
            if (!word.isEmpty() && !STOP_WORDS.contains(word)) {
                tokens.add(word);
            }
        }
        return tokens;
    }

    // Simple Jaccard Similarity to compare a query's tokens with a rule's tokens
    public static double calculateSimilarity(List<String> queryTokens, List<String> ruleTokens) {
        if (queryTokens.isEmpty() || ruleTokens.isEmpty()) return 0.0;
        
        Set<String> intersection = new HashSet<>(queryTokens);
        intersection.retainAll(ruleTokens);
        
        Set<String> union = new HashSet<>(queryTokens);
        union.addAll(ruleTokens);
        
        return (double) intersection.size() / union.size();
    }
}
