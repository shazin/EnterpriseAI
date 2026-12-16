package com.shazinsadakath.enterprise.ai;

import com.shazinsadakath.enterprise.ai.actors.Assistant;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import dev.langchain4j.service.AiServices;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;

public class Main {

    private static final Logger LOGGER = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) throws IOException {
        if (args.length < 1) {
            LOGGER.error("Please provide a prompt as arguments.");
            return;
        }

        ChatModel model = OllamaChatModel.builder()
                .baseUrl("http://localhost:11434")
                .modelName("llama3.2")
                .build();

        Assistant assistant = AiServices.create(Assistant.class, model);
        LOGGER.info(assistant.chat(args[0]));
    }
}
