package org.example.sp1.Bolleywood;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Movies_Servicegg {
    private ChatClient chatClient;

    public Movies_Servicegg(ChatClient.Builder builder){
        this.chatClient = builder.build();
    }
    public List<Movies_Entity>generateMovies(String moviename, String diractor, String releasing_date){
        return chatClient.prompt()
                .user("""
                        Give me the top movies name
                        Including 
                        1. movies name 
                        2.Director of the movies 
                        3.relishing date of the movies 
                        
                        and give me  the all movies of this director direacted movies 
                         
                        Return the result as a list of objects.
                        Do not invent real-world player statistics.
                        """)
                .options(GoogleGenAiChatOptions.builder()
                        .temperature(0.3))
                .call()
                .entity(new ParameterizedTypeReference<List<Movies_Entity>>() {
                });
    }
}
