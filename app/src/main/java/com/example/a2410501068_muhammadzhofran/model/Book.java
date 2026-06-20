package com.example.a2410501068_muhammadzhofran.model;

import java.io.Serializable;

public class Book implements Serializable {
    private int id;
    private String title;
    private String author;
    private String description;
    private int image;
    private String genre;
    private float rating;
    private boolean isFavorite;
    private int music;

    public Book(int id, String title, String author, String description, int image, String genre, float rating, int music) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.description = description;
        this.image = image;
        this.genre = genre;
        this.rating = rating;
        this.music = music;
        this.isFavorite = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getDescription() { return description; }
    public int getImage() { return image; }
    public String getGenre() { return genre; }
    public float getRating() { return rating; }
    public boolean isFavorite() { return isFavorite; }
    public int getMusic() { return music; }
    public void setFavorite(boolean favorite) { isFavorite = favorite; }
}