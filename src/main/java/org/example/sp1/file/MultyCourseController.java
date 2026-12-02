package org.example.sp1.file;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class MultyCourseController {
    private  final MultyCoureseService multyCoureseService;
    public MultyCourseController(MultyCoureseService multyCoureseService){
        this.multyCoureseService=multyCoureseService;
    }
    @GetMapping("/multy-course")
    public  String  gethome(){
        return "home-course";
    }
    @GetMapping("/generate-course")
    public String GenerateCourse(Model model){
        List<CourseEntity>courseEntities=multyCoureseService.generateCourse();
        model.addAttribute("courseEntity",courseEntities);
        return "home-course";
    }
}
