package org.example.sp1.Precties;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class Postgres_Service {
    private  final ChatClient chatClient;
    public Postgres_Service(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    public String generated(String prompt){
        return chatClient.prompt()
                .system("""
                    You are a helpful AI assistant.
                    Answer questions clearly.
                    Explain technical topics in simple English.
                    Use examples whenever necessary.
                    """)
                .user(prompt)
                .call()
                .content();
    }

}
