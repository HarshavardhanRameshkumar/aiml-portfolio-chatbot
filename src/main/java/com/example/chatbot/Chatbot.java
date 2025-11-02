package com.example.chatbot;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import org.json.*;

public class Chatbot {
    private Map<String, List<String>> intentResponses = new HashMap<>();
    private Map<String, List<String>> intentPatterns = new HashMap<>();

    public Chatbot() {
        loadIntents();
    }

    private void loadIntents() {
        try {
            InputStream is = getClass().getResourceAsStream("/intents.json");
            if (is == null) {
                System.err.println("intents.json not found in resources.");
                return;
            }
            String text = new String(is.readAllBytes(), StandardCharsets.UTF_8);
            JSONObject j = new JSONObject(text);
            JSONArray intents = j.getJSONArray("intents");
            for (int i = 0; i < intents.length(); i++) {
                JSONObject intent = intents.getJSONObject(i);
                String tag = intent.getString("tag");
                JSONArray patterns = intent.getJSONArray("patterns");
                JSONArray responses = intent.getJSONArray("responses");
                List<String> pats = new ArrayList<>();
                List<String> res = new ArrayList<>();
                for (int p = 0; p < patterns.length(); p++) pats.add(patterns.getString(p));
                for (int r = 0; r < responses.length(); r++) res.add(responses.getString(r));
                intentPatterns.put(tag, pats);
                intentResponses.put(tag, res);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String predictIntent(String text) {
        text = text.toLowerCase();
        // simple pattern matching: check if any pattern word appears
        for (var entry : intentPatterns.entrySet()) {
            for (String patt : entry.getValue()) {
                if (text.contains(patt.toLowerCase())) return entry.getKey();
            }
        }
        return "fallback";
    }

    public String getResponse(String text) {
        String intent = predictIntent(text);
        List<String> responses = intentResponses.getOrDefault(intent, List.of("Sorry, I didn't understand."));
        Random rnd = new Random();
        return responses.get(rnd.nextInt(responses.size()));
    }

    public static void main(String[] args) {
        Chatbot bot = new Chatbot();
        Scanner sc = new Scanner(System.in);
        System.out.println("Java Chatbot ready. Type 'quit' to exit.");
        while (true) {
            System.out.print("You: ");
            String line = sc.nextLine();
            if (line == null) break;
            line = line.trim();
            if (line.equalsIgnoreCase("quit") || line.equalsIgnoreCase("exit")) {
                System.out.println("Bot: Goodbye!"); break;
            }
            System.out.println("Bot: " + bot.getResponse(line));
        }
        sc.close();
    }
}
