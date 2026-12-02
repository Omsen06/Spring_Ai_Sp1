package org.example.sp1.New_Movies;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

@Controller
public class Movies_Controller {
    private ChatClient chatClient;
    private  Movies_Service moviesService;

    public  Movies_Controller(Movies_Service moviesService, ChatClient.Builder builder){
        this.chatClient=builder.build();
        this.moviesService=moviesService;
    }
    @GetMapping("/11")
    public String moviescontroller(){
        return "moviess";
    }

    @PostMapping("/movies/generate")
    public String saveddata(Model model, @RequestParam String country, @RequestParam int number,@RequestParam String movietittle){
        List<Movies_Entity>mov =moviesService.generate(number,country,movietittle);
        model.addAttribute("mov",mov);
        return "moviess";

    }

    @GetMapping("/token2")
    @ResponseBody
    public String compareToken(){
        ChatResponse response=chatClient.prompt()
                .user("explain what is java.")
                .options(GoogleGenAiChatOptions.builder())
                .call()
                .chatResponse();
        String text=response.getResult().getOutput().getText();
        String finishReason=response.getResult().getMetadata().getFinishReason();
        String model=response.getMetadata().getModel();
        Usage usage=response.getMetadata().getUsage();
        Integer inputTokens=usage.getPromptTokens();
        Integer outputTokens=usage.getCompletionTokens();
        Integer totalTokens=usage.getTotalTokens();

        return "<pre>"
                +"Answer:"+text +"\n \n"
                +"Finish  Reason:"+finishReason+"\n \n"
                +"Model:"+model+"\n \n"
                +"InputTokens:"+inputTokens+"\n \n"
                +"OutputTokens:"+outputTokens+"\n \n"
                +"TotalTokens:"+totalTokens+"\n \n"
                +"</pre>";
    }
}
