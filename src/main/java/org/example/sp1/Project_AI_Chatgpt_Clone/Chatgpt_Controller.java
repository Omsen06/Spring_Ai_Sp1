package org.example.sp1.Project_AI_Chatgpt_Clone;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.annotation.processing.Generated;

@Controller
public class Chatgpt_Controller {
    private Chatgpt_Service chatgptService;
    public Chatgpt_Repo chatgptRepo;

    public  Chatgpt_Controller(Chatgpt_Service chatgptService,Chatgpt_Repo chatgptRepo){
        this.chatgptRepo=chatgptRepo;
        this.chatgptService=chatgptService;
    }

    @GetMapping("chat")
    public String chatgpt(){
        return "chatgpt";
    }
    @PostMapping("/chatgpt-ai")
    public String cahtgptai(Model model, @RequestParam String question){
        model.addAttribute("question",question);
    return "chatgpt";

    }

}
