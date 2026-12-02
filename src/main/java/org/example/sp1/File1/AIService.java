package org.example.sp1.File1;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class

AIService {
    private final ChatClient chatClient;
    public AIService(ChatClient chatClient){
        this.chatClient=chatClient;
    }
    public String generateWithDefult(String promt){
        return chatClient.prompt()
                .user(promt)
                .call()
                .content();
    }
    public String generateWithLowTempreture(String promt){
        return chatClient.prompt()
                .user(promt)
                .options(GoogleGenAiChatOptions.builder().temperature(0.1))
                .call()
                .content();
    }
}
