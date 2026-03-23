package com.example.exerciseweek10;

public class Movie {
    private String title;
    private int year;
    private String genre;
    private int posterResId;
    // If poster image is not found, set to 0

    // Constructor with basic null and validity checks
    public Movie(String title, int year, String genre, int posterResId) {
        this.title = (title != null && !title.isEmpty()) ? title : "Unknown Title";
        this.year = (year > 0) ? year : 0;
        this.genre = (genre != null && !genre.isEmpty()) ? genre : "Unknown Genre";
        this.posterResId = posterResId;
    }

    // Getter and Setter methods with basic error checking
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if (title != null && !title.isEmpty()) {
            this.title = title;
        }
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (year > 0) {
            this.year = year;
        }
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if (genre != null && !genre.isEmpty()) {
            this.genre = genre;
        }
    }

    public int getPosterResId() {
        return posterResId;
    }

    public void setPosterResId(int posterResId) {
        this.posterResId = posterResId;
    }
}
