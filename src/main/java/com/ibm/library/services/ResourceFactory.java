package com.ibm.library.services;

import com.ibm.library.models.Book;
import com.ibm.library.models.Resource;

/**
 * Factory Pattern: Handles object creation logic.
 */
public class ResourceFactory {

    public static Resource createResource(String type, String id, String title, String extraInfo) {
        if (type.equalsIgnoreCase("BOOK")) {
            return new Book(id, title, extraInfo);
        }
        // This is where you'd add "DVD" or "Magazine" later
        throw new IllegalArgumentException("Unknown resource type: " + type);
    }
}