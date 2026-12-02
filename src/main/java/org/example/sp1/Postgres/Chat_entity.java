package org.example.sp1.Postgres;

import jakarta.persistence.*;

@Entity
@Table(name = "saved_chat")
public class Chat_entity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String user_chat;
    private String system_res;

    public Chat_entity() {
    }

    public Chat_entity(Long id, String user_chat, String system_res) {
        this.id = id;
        this.user_chat = user_chat;
        this.system_res = system_res;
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

    public String getSystem_res() {
        return system_res;
    }

    public void setSystem_res(String system_res) {
        this.system_res = system_res;
    }
}