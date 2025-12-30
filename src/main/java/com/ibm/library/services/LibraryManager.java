package com.ibm.library.services;

import com.ibm.library.models.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 * Singleton Pattern: Ensures only one central manager handles the library.
 */
public class LibraryManager {
    private static LibraryManager instance;
    private final Map<String, Resource> inventory;

    // Private constructor prevents other classes from creating new managers
    private LibraryManager() {
        this.inventory = new HashMap<>();
    }

    public static synchronized LibraryManager getInstance() {
        if (instance == null) {
            instance = new LibraryManager();
        }
        return instance;
    }

    public void addResource(Resource resource) {
        inventory.put(resource.getId(), resource);
    }

    public Resource getResource(String id) {
        return inventory.get(id); // O(1) Search Complexity
    }
}