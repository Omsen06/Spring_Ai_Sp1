package org.example.sp1.file;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CourseController {
    private  final CourseService courseService;
    public CourseController(CourseService courseService){
        this.courseService=courseService;
    }
    @GetMapping("/course")
    public CourseEntity getcourse(){
        return courseService.generateCourse();
    }

    @GetMapping("/courseDetails")
    public String getCourse()
    {
        CourseEntity course = courseService.generateCourse();
         return "course: " + course.getCoursename()
                +"\n Duration:" +  course.getDurationHourse()
                +"\n Level: " + course.getLevle();
    }


}
