
package org.example.sp1.New_Movies;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class Movies_Service {

    private final ChatClient chatClient;

    public Movies_Service(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public List<Movies_Entity> generate(
            int number,
            String country,
            String movietittle) {

        return chatClient.prompt()
                .user(u -> u.text("""
                        Generate {number} movie details from {country}
                        related to this movie or topic: {movietittle}.

                        You are a movie information expert.
                        Do not invent real-world movie details.
                        If information is unavailable, return null
                        or an empty list.

                        Return the following details:
                        1. Movie title
                        2. Director
                        3. Producer
                        4. Release year
                        5. Genre
                        6. Language
                        7. Main actors
                        8. Actress
                        9. Music director
                        10. Cinematographer
                        11. Duration
                        12. Rating
                        13. Budget
                        14. Box office collection
                        15. Story
                        16. Awards
                        """)
                        .param("number", number)
                        .param("country", country)

                        .param("movietittle", movietittle))
                .call()
                .entity(new ParameterizedTypeReference<List<Movies_Entity>>() {});
    }
}
