package org.example.sp1.Bolleywood;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class Movies_controller {
    private final Movies_Servicegg moviesService;
    public  Movies_controller(Movies_Servicegg moviesService){
        this.moviesService=moviesService;
    }
    @GetMapping("/movies")
    public String moviesname(){
        return "movie";
    }
    @PostMapping("/directors")
    public String director(Model model, @RequestParam String moviename,@RequestParam String diractor, @RequestParam String  releasing_date){
        List<Movies_Entity>derector=moviesService.generateMovies(moviename,diractor,releasing_date);
        model.addAttribute("moviename",moviename);
        model.addAttribute("diractor",diractor);
        model.addAttribute(" releasing_date",releasing_date);
        return "movie";
    }
}
