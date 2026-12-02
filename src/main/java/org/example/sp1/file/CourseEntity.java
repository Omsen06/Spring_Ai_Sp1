package org.example.sp1.file;


public class CourseEntity {

    private  String coursename ;
    private int durationHourse;
    private String levle;

    public CourseEntity() {
    }

    public CourseEntity(String coursename, int durationHourse, String levle) {
        this.coursename = coursename;
        this.durationHourse = durationHourse;
        this.levle = levle;
    }

    public String getCoursename() {
        return coursename;
    }

    public void setCoursename(String coursename) {
        this.coursename = coursename;
    }

    public int getDurationHourse() {
        return durationHourse;
    }

    public void setDurationHourse(int durationHourse) {
        this.durationHourse = durationHourse;
    }

    public String getLevle() {
        return levle;
    }

    public void setLevle(String levle) {
        this.levle = levle;
    }
}
