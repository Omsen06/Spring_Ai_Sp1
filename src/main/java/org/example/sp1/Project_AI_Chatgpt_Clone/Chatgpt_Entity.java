package org.example.sp1.Project_AI_Chatgpt_Clone;

import jakarta.persistence.*;

@Entity

@Table(name = "chatgpt_entity")
public class Chatgpt_Entity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String user_chat;

    private String system_resp;

    public Chatgpt_Entity() {
    }

    public Chatgpt_Entity(Long id, String user_chat, String system_resp) {
        this.id = id;
        this.user_chat = user_chat;
        this.system_resp = system_resp;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUser_chat() {
        return user_chat;
    }

    public void setUser_chat(String user_chat) {
        this.user_chat = user_chat;
    }

    public String getSystem_resp() {
        return system_resp;
    }

    public void setSystem_resp(String system_resp) {
        this.system_resp = system_resp;
    }
}

