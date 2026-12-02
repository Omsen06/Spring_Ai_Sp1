package org.example.sp1.Precties;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class P1Service {
    private final ChatClient chatClient;

    public P1Service(ChatClient chatClient)
    {
        this.chatClient=chatClient;
    }
     public String generatewithDefault(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
     }
     public String generatewithLowTempreture(String prompt){
        return chatClient.prompt()
                .user(prompt)
                .options(GoogleGenAiChatOptions.builder().temperature(0.8))
                .call()
                .content();
     }

}
