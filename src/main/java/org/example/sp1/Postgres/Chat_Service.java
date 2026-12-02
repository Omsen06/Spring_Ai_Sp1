
package org.example.sp1.Postgres;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class Chat_Service {

    private final ChatClient chatClient;

    public Chat_Service(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String generated(String prompt) {

        return chatClient.prompt()
                .system("You are an AI assistant. Explain every topic in simple English language.")
                .user(prompt)
                .call()
                .content();
    }
}
