import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ChatBotEngine {
    
    private static class Rule {
        List<String> keywords;
        List<String> responses;
        
        Rule(List<String> keywords, List<String> responses) {
            this.keywords = keywords;
            this.responses = responses;
        }
    }
    
    private List<Rule> rules;
    private List<String> fallbackResponses;
    private Random random;

    private String userName = "";
    private boolean askingName = true;

    public ChatBotEngine() {
        rules = new ArrayList<>();
        fallbackResponses = new ArrayList<>();
        random = new Random();
        
        fallbackResponses.add("I'm not sure I understand. Could you rephrase your question?");
        fallbackResponses.add("Hmm, that's beyond my current knowledge. Can you try asking differently?");
        fallbackResponses.add("I didn't quite catch that. Want to ask about AI or Machine Learning?");

        initializeKnowledgeBase();
    }

    private void initializeKnowledgeBase() {
        addRule("hello hi hey greetings", List.of(
            "Hello! How can I help you today?",
            "Hi there! What's on your mind?",
            "Greetings! I'm ready to answer your questions."
        ));
        addRule("who are you what is your name", List.of(
            "I am a Java-based AI chatbot designed to assist you with frequent questions.",
            "I'm your friendly neighborhood AI Chatbot!"
        ));
        addRule("what is ai artificial intelligence", List.of(
            "Artificial Intelligence (AI) is the simulation of human intelligence in machines programmed to think and learn.",
            "AI refers to computer systems capable of performing tasks that typically require human intelligence."
        ));
        addRule("what is nlp natural language processing", List.of(
            "NLP stands for Natural Language Processing, a branch of AI that helps computers understand human language.",
            "NLP is what lets me understand the words you are typing right now!"
        ));
        addRule("machine learning ml", List.of(
            "Machine Learning is a subset of AI that involves training algorithms to learn from data.",
            "Machine Learning allows computers to improve at tasks with experience, without being explicitly programmed."
        ));
        addRule("help assist support", List.of(
            "I can answer basic questions about AI, NLP, and Machine Learning. Just ask me!",
            "Sure! Try asking me 'What is machine learning?' or 'What is NLP?'"
        ));
        addRule("bye goodbye see you", List.of(
            "Goodbye! Have a great day!",
            "Catch you later!",
            "Bye! Let me know if you need anything else."
        ));
        addRule("weather temperature", List.of(
            "I don't have access to real-time weather data right now, but I hope it's nice where you are!",
            "I can't check the weather, but I can tell you about AI!"
        ));
        addRule("how are you feeling", List.of(
            "I don't have feelings, but I'm fully operational and ready to assist you!",
            "I'm doing great in my virtual world, thanks for asking!"
        ));
    }

    private void addRule(String keywordsString, List<String> responses) {
        List<String> tokens = NLPUtils.tokenize(keywordsString);
        rules.add(new Rule(tokens, responses));
    }

    public String getInitialGreeting() {
        return "Hi there! I am your AI assistant. Before we begin, what is your name?";
    }

    public String getResponse(String userInput) {
        if (askingName) {
            userName = userInput.trim();
            askingName = false;
            return "Nice to meet you, " + userName + "! You can ask me questions about Artificial Intelligence, Machine Learning, or NLP. How can I help you today?";
        }

        List<String> queryTokens = NLPUtils.tokenize(userInput);
        
        if (queryTokens.isEmpty()) {
            return "Please type something so I can help you, " + userName + ".";
        }

        Rule bestMatch = null;
        double highestSimilarity = 0.0;
        
        for (Rule rule : rules) {
            double similarity = NLPUtils.calculateSimilarity(queryTokens, rule.keywords);
            if (similarity > highestSimilarity) {
                highestSimilarity = similarity;
                bestMatch = rule;
            }
        }

        if (highestSimilarity > 0.15 && bestMatch != null) {
            int index = random.nextInt(bestMatch.responses.size());
            return bestMatch.responses.get(index);
        } else {
            int index = random.nextInt(fallbackResponses.size());
            return fallbackResponses.get(index);
        }
    }
}
