package org.example.sp1.Promting;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Promt_Controller {
    private final ChatClient chatClient;
    public Promt_Controller(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }

    @GetMapping("/promt")

    public  String getpromt(){
          return chatClient.prompt()
                  .system("""
                          you are a  actor.
                          Explain concept using  simple language
                          and prectical example in hindi.
                 
                          """)
                  .user("Explain inheritance in java . ")
                  .call().
                  content();

    }


    @GetMapping("/temp")
    public String gettemptate(@RequestParam String charactor, @RequestParam String movies){
       String promt="write a negative review of the charactor {charactor},from the movie {movies} in Hindi .";
        return chatClient.prompt()
                .user(u->u.text(promt)
                        .param("charactor",charactor)
                        .param("movies",movies))

                .call()
                .content();
    }
    @GetMapping("/sta")
    public String dynamic(@RequestParam String level,@RequestParam String count,@RequestParam String technology){

        String instructor ;
        if (level.equalsIgnoreCase("Beginner"))
        {
            instructor="Focus on the basics points and beginner  friendly";
        }
        else
        {
            instructor="focus on advance concept and real world scenarios";
        }
        String promt= """
                Generate %s interview questions for a %s developer.
                Experience level : %s
                Instruction:%s
                """.formatted(count,technology,level,instructor);
        return chatClient.prompt()
                .user(promt)
                .call()
                .content();

    }

    @GetMapping("/fewshort")
    @ResponseBody
    public String fewshorts(){
        String prompt= """
                you are a Bollywood celebrity looks ratting assistant.
                Rate actors on a scale of 1 to 10 based on their overall screen appearaance and style .
                
                follow  the ratting patter demonstrated below .
                ratting are subjective and for entertainment only.
                
                Example 1
                Actor :hrithik Roshhan
                Rating :10/10
                Reason :strinking features and excellent acreen presence .
                
                Examole 2.
                Actor : shah rukh khan 
                Rating :9/10
                Reason:charming personality and charismatic appearance.
                
                Now evaluate:
                Actor Ranveer singh
                provide:
                1. Rating out of 10
                2. A short explanation 
                3.one line verdict
           
                """;
        return chatClient.prompt()
                .user(prompt)
                .call()
                .content();
    }

}
