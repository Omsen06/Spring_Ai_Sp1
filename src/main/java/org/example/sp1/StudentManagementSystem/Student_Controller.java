//package org.example.sp1.StudentManagementSystem;
//
//import org.springframework.stereotype.Controller;
//import org.springframework.ui.Model;
//import org.springframework.web.bind.annotation.*;
//
//@Controller
//public class Student_Controller {
//
//    private final Student_Service studentService;
//
//    public Student_Controller(Student_Service studentService) {
//        this.studentService = studentService;
//    }
//
//    @GetMapping("/student-management")
//    public String home() {
//        return "student";
//    }
//
//    @PostMapping("/student-form")
//    public String askQuestion(
//            @RequestParam String question,
//            Model model) {
//
//        String answer = studentService.askStudent(question);
//
//        model.addAttribute("question", question);
//        model.addAttribute("students", answer);
//
//        return "student";
//    }
//}