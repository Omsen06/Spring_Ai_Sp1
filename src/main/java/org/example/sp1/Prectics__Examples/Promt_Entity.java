package org.example.sp1.Prectics__Examples;

public class Promt_Entity {

    private String singername;
    private String country;
    private int dateofbirth;
    private String musicgenre;
    private String fomussong;
    private String language;
    private String award;
    private String biography;
    private int totalsong;

    public Promt_Entity() {
    }

    public Promt_Entity(String singername, String country, int dateofbirth, String musicgenre, String fomussong, String language, String award, String biography, int totalsong) {
        this.singername = singername;
        this.country = country;
        this.dateofbirth = dateofbirth;
        this.musicgenre = musicgenre;
        this.fomussong = fomussong;
        this.language = language;
        this.award = award;
        this.biography = biography;
        this.totalsong=totalsong;

            }

    public String getSingername() {
        return singername;
    }

    public void setSingername(String singername) {
        this.singername = singername;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getDateofbirth() {
        return dateofbirth;
    }

    public void setDateofbirth(int dateofbirth) {
        this.dateofbirth = dateofbirth;
    }

    public String getMusicgenre() {
        return musicgenre;
    }

    public void setMusicgenre(String musicgenre) {
        this.musicgenre = musicgenre;
    }

    public String getFomussong() {
        return fomussong;
    }

    public void setFomussong(String fomussong) {
        this.fomussong = fomussong;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getAward() {
        return award;
    }

    public void setAward(String award) {
        this.award = award;
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        this.biography = biography;
    }

    public int getTotalsong() {
        return totalsong;
    }

    public void setTotalsong(int totalsong) {
        this.totalsong = totalsong;
    }
}
