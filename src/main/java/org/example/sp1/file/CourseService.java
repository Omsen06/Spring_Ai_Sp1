package org.example.sp1.file;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class CourseService {
    private  final ChatClient chatClient;
    public CourseService(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    public CourseEntity generateCourse(){
        return chatClient.prompt()
                .user("""
                        Suggest a java  Course
                      
                        INcluding the followwing details:
                        1. Course name 
                        Duration in hours
                        3.Defficulty level
                       Return all 5 courses as a list. """)
                .call()
                .entity(CourseEntity.class);
    }
}
