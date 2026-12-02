package org.example.sp1.Prectics__Examples;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Promt_service {
    private  final ChatClient chatClient;

    public Promt_service(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    public List<Promt_Entity> generated(String country,
                                      String singer )
    {
        return chatClient.prompt()
                .user(u -> u.text("""
                     Generate a list of popular singers from {country}.
                     Singer name: {singer}
          
                   1. If singer name is empty, generate popular singers from the country.
                   2. If singer name is provided, include that singer first.
                   3. Include other popular singers from the same country.
                   4. Avoid duplicate singers.
                   5. Do not invent real-world information
     
                 Return the following details:
                 1. Singer name
                 2. Country
                 3. Date of birth
                 4. Music genre
                 5. Famous songs
                 6. Debut song
                 7. Debut year
                 8. Languages
                 9. Awards
                 10. Biography
                 11. Total song
                 """)
                        .param("country",country)
                        .param("singer",singer))
                .call()
                .entity(new ParameterizedTypeReference<List<Promt_Entity>>() {});


    }
}
