package org.example.sp1.file;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class MultyCoureseService {
    private  final ChatClient chatClient;
    public MultyCoureseService(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    public List<CourseEntity> generateCourse(){
        return Collections.singletonList(chatClient.prompt()
                .user("""
                        Suggest a java Course
                     
                      INcluding the followwing details:
                        1. Course name 
                        2. Duration in hours
                        3.Defficulty level
                        Return the info in the request structure  """)
                .call()
                .entity(new ParameterizedTypeReference<CourseEntity>() {
                }));
    }
}


