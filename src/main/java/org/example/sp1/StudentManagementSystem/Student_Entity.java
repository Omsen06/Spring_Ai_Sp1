//package org.example.sp1.StudentManagementSystem;
//
//import jakarta.persistence.*;
//import org.springframework.web.bind.annotation.GetMapping;
//
//@Entity
//@Table(name = "student")
//public class Student_Entity {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//
//    private Long id ;
//    private String Student_name;
//    private int clas;
//    private String section ;
//    private String father_name ;
//    private String mother_name;
//    private String address;
//    private Long contact;
//    private String status;
//
//    public Student_Entity() {
//    }
//
//    public Student_Entity(Long id, String student_name, int clas, String section, String father_name, String mother_name, String address, Long contact, String status) {
//        this.id = id;
//        Student_name = student_name;
//        this.clas = clas;
//        this.section = section;
//        this.father_name = father_name;
//        this.mother_name = mother_name;
//        this.address = address;
//        this.contact = contact;
//        this.status = status;
//    }
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getStudent_name() {
//        return Student_name;
//    }
//
//    public void setStudent_name(String student_name) {
//        Student_name = student_name;
//    }
//
//    public int getClas() {
//        return clas;
//    }
//
//    public void setClas(int clas) {
//        this.clas = clas;
//    }
//
//    public String getSection() {
//        return section;
//    }
//
//    public void setSection(String section) {
//        this.section = section;
//    }
//
//    public String getFather_name() {
//        return father_name;
//    }
//
//    public void setFather_name(String father_name) {
//        this.father_name = father_name;
//    }
//
//    public String getMother_name() {
//        return mother_name;
//    }
//
//    public void setMother_name(String mother_name) {
//        this.mother_name = mother_name;
//    }
//
//    public String getAddress() {
//        return address;
//    }
//
//    public void setAddress(String address) {
//        this.address = address;
//    }
//
//    public Long getContact() {
//        return contact;
//    }
//
//    public void setContact(Long contact) {
//        this.contact = contact;
//    }
//
//    public String getStatus() {
//        return status;
//    }
//
//    public void setStatus(String status) {
//        this.status = status;
//    }
//}
