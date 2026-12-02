package org.example.sp1.Project_AI_Chatgpt_Clone;

import jakarta.persistence.Entity;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class Chatgpt_Service {
    private ChatClient chatClient;
    public Chatgpt_Service(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
     public String Generated(String prompt){
        return chatClient.prompt()
                .system("""
                    You are a helpful AI assistant.
                    Answer questions clearly.
                    Explain technical topics in simple English.
                    Use examples whenever necessary.
                    """)
                .user(prompt)
                .options(GoogleGenAiChatOptions.builder()
                        .temperature(0.9))
                .call()
                .content();
     }
}
