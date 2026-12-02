package org.example.sp1.Promting;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Service
public class Promt_Service {
    private final ChatClient chatClient;

    public Promt_Service(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    public String generated(String promt){
        String response=chatClient.prompt()
                .system("you are the helpful AI assistance, Answer in simple ln English")
                .user(promt)
                .call()
                .content();
        return response;
    }


}
