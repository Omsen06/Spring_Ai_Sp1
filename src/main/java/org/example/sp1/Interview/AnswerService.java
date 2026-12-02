package org.example.sp1.Interview;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AnswerService {
    public final ChatClient chatClient;

public AnswerService(ChatClient.Builder builder) {
    this.chatClient = builder.build();
}
    public String generateAnswer(String technology , String difficaulty, String question){
     return chatClient.prompt()
             .system("""
                     You are an experienced technical
                     interview teacher
                     Explain concepts in simple English.
                     Give a clear, structured answer.
                     Include an example when useful.
                     """)
             .user(UserSpec ->UserSpec
                     .text("""
                             Answer this interview question.
                             Technology: {technology}
                             Difficulty: {difficulty}
                             Question: {question}
                             Keep the answer suitable for
                             the selected difficulty level.
                             """)
                     .param("technology",technology)
                     .param("difficulty",difficaulty)
                     .param("question",question))
             .call()
             .content();
    }
}
