package org.example.sp1.New_Movies;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Token {
    private final ChatClient chatClient;

    public Token(ChatClient.Builder builder){
        this.chatClient=builder.build();

    }
    @GetMapping("/token")
    @ResponseBody
    public String compareToken() {
        String answer = chatClient.prompt()
                .user("Explain what is spring boot is.")
                .options(GoogleGenAiChatOptions.builder()
                        .maxOutputTokens(5000))
                .call()
                .content();
        return answer;
    }

}
