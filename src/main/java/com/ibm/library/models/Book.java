package com.ibm.library.models;

public class Book extends Resource {
    private final String author;

    public Book(String id, String title, String author) {
        super(id, title); // Passes ID and Title to the Resource class
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
}
