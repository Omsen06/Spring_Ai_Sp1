package org.example.sp1.Precties;

import org.checkerframework.checker.units.qual.C;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class P1controller {
private P1Service p1Service;
 public P1controller (P1Service p1Service){
     this.p1Service=p1Service; }
    @GetMapping("/spr")
    public  String picon(){
     return "p1";
    }
@PostMapping("/genai")
    public String generatedai(Model model, @RequestParam String prompt , @RequestParam String mode){
     model.addAttribute("prompt",prompt);
     model.addAttribute("mode",mode);
     try{
         String response;
         if("override".equals(mode)){
             response=p1Service.generatewithLowTempreture(prompt);
             model.addAttribute("tempreture ",0.8);
         }else {
             response=p1Service.generatewithDefault(prompt);
             model.addAttribute("tempreture ",0.5);
         }

     }catch (Exception e){
         model.addAttribute("error","Unable to generate  a response . plese try agian?");
     }
     return "p1";
}

}
