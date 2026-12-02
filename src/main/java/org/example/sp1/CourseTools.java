package org.example.sp1;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class CourseTools {
    @Tool(description = "Get details about a course offered by xansa it solution ")
    public String getCoursedetails(String CourseName){
        if (CourseName.equalsIgnoreCase("Spring AI")){
            return """
                    Course: Sprng AI
                    Duration: 90 hourse 
                    mode:Online and offline 
                    fees: 2900rs
                    Topics:
                    Spring ai 
                    Google gemini 
                    promt Engineering 
                    Rag
                    """;
        }
        else {
            return """
                    Couse not found
                    """;
        }
    }
}
