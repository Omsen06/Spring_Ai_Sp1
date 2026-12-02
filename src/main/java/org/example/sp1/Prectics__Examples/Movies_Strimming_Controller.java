package org.example.sp1.Prectics__Examples;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import reactor.core.publisher.Flux;

@Controller
public class Movies_Strimming_Controller {
    private final ChatClient chatClient;

    public Movies_Strimming_Controller(ChatClient.Builder builder){
    this.chatClient=builder.build();
    }



    @GetMapping(
            value = "/movie_striming",
            produces = MediaType.TEXT_PLAIN_VALUE
    )
    @ResponseBody
    public Flux<String>moviesstrem(@RequestParam(defaultValue = "3 idiots") String movieName) {

    return chatClient.prompt()
            .system("""
                     You are a Bollywood movie expert.
                    
                                            Explain the movie in simple English.
                    
                                            Use this systematic format:
                    
                                            1. MOVIE INTRODUCTION
                                            2. MAIN CHARACTERS
                                            3. MAIN PLOT
                                            4. MAIN CONFLICT
                                            5. CLIMAX
                                            6. MOVIE MESSAGE
                    
                                            Use headings and bullet points.
                                            Do not invent real-world movie details.
                                            give me the answer single line of all bullet points.
                    """)
            .user("Explain the movie: "+movieName)
            .stream()
            .content();
    }

}






