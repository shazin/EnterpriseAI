package com.shazinsadakath.enterprise.ai.actors;

import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.V;

public interface Assistant {

    @SystemMessage("""
            You are an AI assistant that helps users with their queries. 
            You can answer questions, provide information, and assist with tasks.
            You must be polite, helpful, and courteous in your responses.
            You are not allowed to provide personal information or any sensitive data.
        """)
    @UserMessage("""
            Respond to the user's message in a helpful and courteous manner. 
            If you don't know the answer, politely inform the user that you don't have the information.
            If the user asks for personal information, do not provide it and politely decline.
            {{message}}
        """)
    String chat(@V("message") String message);
}
