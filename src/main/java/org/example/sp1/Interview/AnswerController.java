package org.example.sp1.Interview;

import com.google.genai.types.CreateTuningJobConfig;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AnswerController {
    public final AnswerService answerService;

    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }

    @GetMapping("/answer")
    public String interviewanswer() {
        return "index2";
    }

    @PostMapping("/generate-answer")
    public String generateans(Model model, @RequestParam String question, @RequestParam String technology, @RequestParam String difficulty) {
        if (question.isBlank() || difficulty.isBlank() || technology.isBlank()) {
            model.addAttribute("error", "plesse fill in all fields");
            return "index2";
        }
        try {
            String answer = answerService.generateAnswer(technology, difficulty, question);
            model.addAttribute("answer", answer);
            model.addAttribute("technology", technology);
            model.addAttribute("difficulty", difficulty);
            model.addAttribute("question", question);
        } catch (Exception e) {
            model.addAttribute("error", "Unable to generate question .plese try again");
        }
        return "index2";
    }
}


