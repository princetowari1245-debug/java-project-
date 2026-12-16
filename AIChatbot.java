import java.time.LocalTime;
import java.util.*;

public class AIChatbot {
    private static final Scanner sc = new Scanner(System.in);
    private static final Map<String, String> answers = new LinkedHashMap<>();

    private static void trainRules() {
        answers.put("hello", "Hello! How can I help you today?");
        answers.put("hi", "Hi there! What would you like to know?");
        answers.put("your name", "I am CodeAlpha Bot, a Java-based rule chatbot.");
        answers.put("java", "Java is an object-oriented, platform-independent programming language.");
        answers.put("oops", "OOP stands for Object-Oriented Programming. Its pillars include encapsulation, inheritance, polymorphism and abstraction.");
        answers.put("internship", "This is a practice chatbot project for the CodeAlpha Java internship.");
        answers.put("help", "You can ask me about Java, OOP, this internship, or say 'time'.");
        answers.put("time", "The current time is " + LocalTime.now().withNano(0) + ".");
        answers.put("bye", "Goodbye! Have a productive day.");
        answers.put("thank", "You're welcome!");
    }
    private static String respond(String input) {
        String text = input.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\\\s+", " ").trim();
        if (text.isEmpty()) return "Please type a message.";
        // Exact phrase and keyword matching: a simple rule-based NLP approach.
        for (Map.Entry<String,String> rule : answers.entrySet()) {
            if (text.equals(rule.getKey()) || text.contains(rule.getKey()))
                return rule.getValue();
        }
        if (text.contains("how are you")) return "I'm working properly. Thanks for asking!";
        if (text.contains("good morning")) return "Good morning! How can I assist you?";
        return "I did not understand that. Type 'help' to see topics I can answer.";
    }
    public static void main(String[] args) {
        trainRules();
        System.out.println("=== CODEALPHA AI CHATBOT ===");
        System.out.println("Bot: Hello! Type 'help' for topics or 'bye' to exit.");
        while (true) {
            System.out.print("You: ");
            String input = sc.nextLine();
            String reply = respond(input);
            System.out.println("Bot: " + reply);
            String normalized = input.toLowerCase(Locale.ROOT).trim();
            if (normalized.equals("bye") || normalized.equals("exit") || normalized.equals("quit"))
                break;
        }
        System.out.println("Chat ended.");
    }
}
