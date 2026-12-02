package org.example.sp1.CricketExample;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CricketService {

    private final ChatClient chatClient;

    public CricketService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public List<CriketEntity> generateplayers(int number, String country) {

        return chatClient.prompt()
                .user(u -> u.text("""
                        Generate {number} famous cricket player profiles.

                        Country: {country}

                        Include:
                        1. Player name
                        2. Country
                        3. Playing role
                        4. Batting style
                        5. Runs 
                        6. Short description

                        Return the result as a list of objects.
                        Do not invent real-world player statistics.
                        """)
                        .param("number", number)
                        .param("country", country))
                .call()
                .entity(new ParameterizedTypeReference<List<CriketEntity>>() {});
    }
}