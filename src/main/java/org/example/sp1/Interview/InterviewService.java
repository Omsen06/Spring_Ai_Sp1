package org.example.sp1.Interview;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class InterviewService {
    public final ChatClient chatClient;

    public InterviewService (ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    public String generateQuestion(
            String technology,
            String difficalty){
         return chatClient.prompt().user(userSpec ->userSpec
                 .text("""
                         Generate 5 interview questions for the 
                         following technology :{technology}
                         Difficalty level:{difficalty}.
                         Number the questions appropriate for the 
                         specified defficalty.
                         """)
                 .param("technology",technology)
                 .param("difficalty",difficalty))
                 .call()
                 .content();
    }

}
