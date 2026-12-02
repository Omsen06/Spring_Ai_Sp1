package org.example.sp1.Bolleywood;

public class Movies_Entity {
    private  String moviename;
    private String diractor;
    private  String releasing_date;

    public Movies_Entity() {
    }

    public Movies_Entity(String moviename, String diractor, String releasing_date) {
        this.moviename = moviename;
        this.diractor = diractor;
        this.releasing_date = releasing_date;
    }

    public String getMoviename() {
        return moviename;
    }

    public void setMoviename(String moviename) {
        this.moviename = moviename;
    }

    public String getDiractor() {
        return diractor;
    }

    public void setDiractor(String diractor) {
        this.diractor = diractor;
    }

    public String getReleasing_date() {
        return releasing_date;
    }

    public void setReleasing_date(String releasing_date) {
        this.releasing_date = releasing_date;
    }
}
