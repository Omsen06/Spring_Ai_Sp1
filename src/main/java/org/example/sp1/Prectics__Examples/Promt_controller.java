package org.example.sp1.Prectics__Examples;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class Promt_controller {
       private Promt_service promtService;
       private ChatClient chatClient;

    public Promt_controller(Promt_service promtService, ChatClient.Builder builder) {
        this.promtService=promtService;
        this.chatClient=builder.build();
    }
    @GetMapping("/sing")
    public String generated(){
        return "singer";
    }
    @PostMapping("/singer-details")
    public String saveddata(Model model, @RequestParam  String country, @RequestParam String singer){
        List<Promt_Entity> result= promtService.generated(country,singer);
         model.addAttribute("result",result);
         return "singer";
    }


}
