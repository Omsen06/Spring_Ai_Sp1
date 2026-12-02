package org.example.sp1;
import org.example.sp1.CourseTools;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/course-assistant")
public class CourseAssistantController {
    private  final ChatClient chatClient;
   private final CourseTools courseTools;

    public CourseAssistantController(ChatClient.Builder builder, CourseTools courseTools)
    {
        this.chatClient = builder.build();
      this.courseTools = courseTools;
}
@GetMapping
    public String home()
    {
        return "course-assistant";
    }
    @PostMapping("/ask")
    public String ask(@RequestParam String question, Model model)
    {
        String response=chatClient
                .prompt(question)
                .tools(courseTools)
                .call()
                .content();
        model.addAttribute("question",question);
        model.addAttribute("response",response);
        return "course-assistant";
    }
}