//package org.example.sp1;
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/ai")
//public class AIController {
//
//    private final AIRepository aiRepository;
//    private final ChatClient chatClient;
//
//    public AIController(
//            ChatClient.Builder builder,
//            AIRepository aiRepository) {
//
//        this.chatClient = builder.build();
//        this.aiRepository = aiRepository;
//    }
//    @GetMapping
//    public String ask(Model model) {
//
//        model.addAttribute("history", aiRepository.findAll());
//
//        model.addAttribute("question", "");
//        model.addAttribute("response", null);
//        model.addAttribute("animate", false);
//        model.addAttribute("activeId", null);
//
//        return "index";
//    }
//    @PostMapping("/ask")
//    public String askQuestion(
//            @RequestParam String question) {
//
//        String response = chatClient
//                .prompt()
//                .system(
//                        "You are a helpful Java and Spring Boot teacher. " +
//                                "Explain in simple English."
//                )
//                .user(question)
//                .call()
//                .content();
//
//        AI_Entity entity = new AI_Entity(question, response);
//        AI_Entity savedEntity = aiRepository.save(entity);
//        return "redirect:/ai/chat/" + savedEntity.getId();
//    }
//    @GetMapping("/chat/{id}")
//    public String openChat(
//            @PathVariable String id,
//            Model model) {
//
//        AI_Entity chat = aiRepository.findById(id)
//                .orElseThrow(() ->
//                        new IllegalArgumentException(
//                                "Chat not found: " + id));
//
//        model.addAttribute("history", aiRepository.findAll());
//        model.addAttribute("chat", chat);
//        model.addAttribute("question", chat.getQuestion());
//        model.addAttribute("response", chat.getResponse());
//        model.addAttribute("animate", false);
//        model.addAttribute("activeId", chat.getId());
//
//        return "index";
//    }
//}
