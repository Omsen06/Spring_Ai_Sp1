package org.example.sp1.CricketExample;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class CricketController {

    private final CricketService cricketService;

    public CricketController(CricketService cricketService) {
        this.cricketService = cricketService;
    }

    @GetMapping("/crickete")
    public String cricketplayer() {
        return "cricket";
    }

    @PostMapping("/player")
    public String generate(
            @RequestParam int number,
            @RequestParam String country,
            Model model) {

        List<CriketEntity> players =
                cricketService.generateplayers(number, country);

        model.addAttribute("player", players);

        return "cricket";
    }
}