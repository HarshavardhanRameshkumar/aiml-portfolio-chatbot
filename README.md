# SimpleIntentChatbot (Java) - Simple Intermediate
A minimal rule-based intent chatbot in Java. Patterns and responses are stored in `src/main/resources/intents.json`.

## Prerequisites
- Java 11+
- Maven

## Build
```bash
mvn clean package
```
This produces a runnable JAR with dependencies in `target/simple-intent-chatbot-1.0-SNAPSHOT-jar-with-dependencies.jar`.

## Run
```bash
java -jar target/simple-intent-chatbot-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Notes & extensions
- This is intentionally simple: it uses substring matching for intent prediction.
- Extensions: integrate OpenNLP, add machine learning intent classifier, add a web UI, improve pattern matching with regex.
