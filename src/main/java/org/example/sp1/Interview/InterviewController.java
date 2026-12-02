package org.example.sp1.Interview;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InterviewController {
    private final InterviewService interviewService;
    public InterviewController(InterviewService interviewService){
        this.interviewService=interviewService;
    }
    @GetMapping("/interview")
    public String showform(){
        return "index1";
    }
    @PostMapping("/generate")
    public String generateQuestions(@RequestParam String technology, @RequestParam String difficalty, Model model){
        if(technology.isBlank()||difficalty.isBlank()){
            model.addAttribute("error","Plesse fill in all fields questions");
        return "index1";
        }
        try {
            String result=interviewService.generateQuestion(technology,difficalty);
            model.addAttribute("question",result);
            model.addAttribute("technology",technology);
            model.addAttribute("difficalty",difficalty);
        }catch (Exception e) {
            model.addAttribute("error", "Unable to generate question .plese try again");
        }
            return "index1";

    }
}
