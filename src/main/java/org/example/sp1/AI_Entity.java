//package org.example.sp1;
//
//import org.springframework.data.annotation.Id;
//import org.springframework.data.mongodb.core.mapping.Document;
//
//import java.sql.Connection;
//
//@Document(collection ="chat_history")
//public class AI_Entity {
//    @Id
//    private String id;
//    private String conversationId;
//    private String question;
//    private String response;
//
//    public AI_Entity() {
//    }
//
//    public AI_Entity(String id, String conversationId, String question, String response) {
//        this.id = id;
//        this.conversationId = conversationId;
//        this.question = question;
//        this.response = response;
//    }
//
//    public AI_Entity(String question, String response) {
//        this.question = question;
//        this.response = response;
//    }
//
//    public String getId() {
//        return id;
//    }
//
//    public void setId(String id) {
//        this.id = id;
//    }
//
//    public String getConversationId() {
//        return conversationId;
//    }
//
//    public void setConversationId(String conversationId) {
//        this.conversationId = conversationId;
//    }
//
//    public String getQuestion() {
//        return question;
//    }
//
//    public void setQuestion(String question) {
//        this.question = question;
//    }
//
//    public String getResponse() {
//        return response;
//    }
//
//    public void setResponse(String response) {
//        this.response = response;
//    }
//}
