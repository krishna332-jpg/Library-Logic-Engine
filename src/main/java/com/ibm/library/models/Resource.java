package com.ibm.library.models;

import com.ibm.library.interfaces.Borrowable;

public abstract class Resource implements Borrowable {
    private final String id;
    private final String title;
    private boolean available;

    public Resource(String id, String title) {
        this.id = id;
        this.title = title;
        this.available = true; // New items are available by default
    }

    @Override
    public boolean isAvailable() {
        return available;
    }

    @Override
    public void borrowItem(String memberId) {
        if (!available) {
            throw new IllegalStateException("Resource " + id + " is already checked out.");
        }
        available = false;
        System.out.println("Item [" + title + "] successfully borrowed by: " + memberId);
    }

    @Override
    public void returnItem() {
        available = true;
        System.out.println("Item [" + title + "] has been returned.");
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
}