package com.example.a2410501068_muhammadzhofran.model;

import java.util.ArrayList;
import java.util.List;

public class FavoritesManager {
    private static FavoritesManager instance;
    private List<Book> favorites;

    private FavoritesManager() {
        favorites = new ArrayList<>();
    }

    public static FavoritesManager getInstance() {
        if (instance == null) {
            instance = new FavoritesManager();
        }
        return instance;
    }

    public void addFavorite(Book book) {
        for (Book b : favorites) {
            if (b.getId() == book.getId()) return;
        }
        book.setFavorite(true);
        favorites.add(book);
    }

    public void removeFavorite(Book book) {
        favorites.removeIf(b -> b.getId() == book.getId());
        book.setFavorite(false);
    }

    public boolean isFavorite(Book book) {
        for (Book b : favorites) {
            if (b.getId() == book.getId()) return true;
        }
        return false;
    }

    public List<Book> getFavorites() {
        return favorites;
    }
}