package org.example.sp1.AI_Analysis;

import com.google.protobuf.Internal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
public class AI_document_controller {
    private final DocumentService documentService;

    public AI_document_controller(DocumentService documentService){
        this.documentService=documentService;
    }

    @GetMapping("/ai")
    public String documentcontroller(){
        return "document";
    }

    @PostMapping("/aidocument")
    public String aidocument(Model model , @RequestParam  String document,@RequestParam String text ){
        model.addAttribute("document",document);
        model.addAttribute("text",text);
     try{
         Map<String,Object> result=documentService.analyze(document,text);
         model.addAttribute("result",result);

     }catch (Exception e){
         model.addAttribute("error",
                 "Document analysis failed: " + e.getMessage());
     }

     return "document";

    }
}
