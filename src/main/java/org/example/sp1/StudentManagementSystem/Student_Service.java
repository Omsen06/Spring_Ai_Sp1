//package org.example.sp1.StudentManagementSystem;
//
//import org.springframework.ai.chat.client.ChatClient;
//import org.springframework.stereotype.Service;
//
//import java.util.List;
//
//@Service
//public class Student_Service {
//
//    private final ChatClient chatClient;
//    private final Student_Repo studentRepo;
//
//    public Student_Service(
//            ChatClient.Builder builder,
//            Student_Repo studentRepo) {
//
//        this.studentRepo = studentRepo;
//        this.chatClient = builder.build();
//    }
//
//    public String askStudent(String question) {
//        List<Student_Entity> students = studentRepo.findAll();
//        String studentData = students.toString();
//        return chatClient.prompt()
//
//                .system("""
//                    You are a Student Management AI Assistant.
//
//                    Answer the user's question using only
//                    the supplied student database records.
//
//                    Rules:
//                    - Never invent student information.
//                    - Return only matching student information.
//                    - If no matching record exists, say so.
//                    - Give answers in a clear format.
//                    """)
//
//                .user("""
//                    Student Database:
//                    %s
//
//                    User Question:
//                    %s
//                    """.formatted(studentData, question))
//
//                .call()
//                .content();
//    }
//}