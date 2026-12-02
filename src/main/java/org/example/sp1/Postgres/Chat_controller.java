package org.example.sp1.Postgres;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class Chat_controller {

    private final Chat_Service chatService;
    private final Chat_Repo chatRepo;

    public Chat_controller(Chat_Service chatService, Chat_Repo chatRepo) {
        this.chatService = chatService;
        this.chatRepo = chatRepo;
    }

    @GetMapping("/chatcontroller")
    public String Generated() {
        return "chat";
    }
}