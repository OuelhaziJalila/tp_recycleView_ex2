package com.example.recyclerviewmovie;

public class Movie {
    private String title;
    private int imgURL;

    // Constructeur
    public Movie(String title, int imgURL) {
        this.title = title;
        this.imgURL = imgURL;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public int getImgURL() {
        return imgURL;
    }

    // Setters (optionnel)
    public void setTitle(String title) {
        this.title = title;
    }

    public void setImgURL(int imgURL) {
        this.imgURL = imgURL;
    }
}