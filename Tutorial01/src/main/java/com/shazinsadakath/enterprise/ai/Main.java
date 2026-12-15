package com.shazinsadakath.enterprise.ai;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

public class Main {

    public static void main(String... args) {
        if (args.length == 0) {
            System.out.println("Please provide a prompt as an argument.");
            return;
        }

        // Create an instance of the OllamaChatModel with the specified parameters
        // needs ollama server running at http://localhost:11434 with the model llama3.2
        ChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .build();

        System.out.println(model.chat(args[0]));
    }
}
