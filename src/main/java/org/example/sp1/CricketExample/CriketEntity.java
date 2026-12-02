package org.example.sp1.CricketExample;

public class CriketEntity {

    private String name;
    private String country;
    private String role;
    private String battingStyle;
    private String description;
    private int run;

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getRole() {
        return role;
    }

    public String getBattingStyle() {
        return battingStyle;
    }

    public String getDescription() {
        return description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public void setBattingStyle(String battingStyle) {
        this.battingStyle = battingStyle;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getRun() {
        return run;
    }

    public void setRun(int run) {
        this.run = run;
    }
}