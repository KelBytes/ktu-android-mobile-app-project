package com.kelbytes.bookwise;

import java.util.List;

public class GenreRows {
    private List<Book> books;
    private String genre;

    public List<Book> getBooks() { return books; }
    public void setBooks(List<Book> value) { this.books = value; }

    public String getGenre() { return genre; }
    public void setGenre(String value) { this.genre = value; }
}
