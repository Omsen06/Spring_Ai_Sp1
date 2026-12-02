package org.example.sp1.Precties;

import java.util.List;


public class Emp_Entity {
    private String employeeName;
    private String department;
    private String performanceLevel;
    private List<String> skills;
    private List<String> strengths;
    private List<String> improvements;

    public Emp_Entity() {
    }

    public Emp_Entity(String employeeName, String department, String performanceLevel, List<String> skills, List<String> strengths, List<String> improvements) {
        this.employeeName = employeeName;
        this.department = department;
        this.performanceLevel = performanceLevel;
        this.skills = skills;
        this.strengths = strengths;
        this.improvements = improvements;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getPerformanceLevel() {
        return performanceLevel;
    }

    public void setPerformanceLevel(String performanceLevel) {
        this.performanceLevel = performanceLevel;
    }

    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public List<String> getStrengths() {
        return strengths;
    }

    public void setStrengths(List<String> strengths) {
        this.strengths = strengths;
    }

    public List<String> getImprovements() {
        return improvements;
    }

    public void setImprovements(List<String> improvements) {
        this.improvements = improvements;
    }
}