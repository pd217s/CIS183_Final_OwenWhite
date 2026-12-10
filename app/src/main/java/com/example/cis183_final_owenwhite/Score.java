package com.example.cis183_final_owenwhite;

public class Score {
    private int id;
    private int remainingScore;
    private String email;



    public Score(int id, int remainingScore, String email) {
        this.id = id;
        this.remainingScore = remainingScore;
        this.email = email;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRemainingScore() {
        return remainingScore;
    }

    public void setRemainingScore(int remainingScore) {
        this.remainingScore = remainingScore;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Score{" +
                "id=" + id +
                ", remainingScore=" + remainingScore +
                ", email='" + email + '\'' +
                '}';
    }
}
