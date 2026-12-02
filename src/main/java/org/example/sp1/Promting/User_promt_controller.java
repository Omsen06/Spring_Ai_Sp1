package org.example.sp1.Promting;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class User_promt_controller {
    private Promt_Service promtService;

    public User_promt_controller(Promt_Service promtService) {
        this.promtService = promtService;
    }
  @GetMapping("/userp")
    public String user_promt(){
        return "userpro";
  }

    @PostMapping("/user-generate")
    public String home(Model model, @RequestParam String promt){
        String response=promtService.generated(promt);
        model.addAttribute("question",response);
        model.addAttribute("response",promt);
        return "userpro";
  }

}