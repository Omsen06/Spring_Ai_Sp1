package org.example.sp1.File1;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AIController2 {
    private AIService aiService;

    public AIController2(AIService aiService){
        this.aiService=aiService;
    }
    @GetMapping("/aicon")

    public String aicontroller(){
        return "home";
    }
    @PostMapping("/generated")
    public String generated(@RequestParam String prompt, @RequestParam String mode, Model model){
        model.addAttribute("prompt",prompt);
        model.addAttribute("mode",mode);
        try{
            String response;
            if("override".equals(mode)){
                response=aiService.generateWithLowTempreture(prompt);
                model.addAttribute("tempreture",0.1);
            }
            else {
                response=aiService.generateWithDefult(prompt);
                model.addAttribute("tempreture",0.9);
            }
            model.addAttribute("response",response);
        }catch (Exception e){
            model.addAttribute("error","Unable to generate  a response . plese try agian?");
        }
        return "home";
    }

}
