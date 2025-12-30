package com.ibm.library.services;

import com.ibm.library.models.Resource;

public class MainApp {
    public static void main(String[] args) {
        // Get the single manager instance
        LibraryManager manager = LibraryManager.getInstance();

        // The Factory now creates the book for us
        Resource book1 = ResourceFactory.createResource("BOOK", "B002", "Clean Code", "Robert Martin");
        manager.addResource(book1);

        System.out.println("--- Testing Factory & Singleton Integration ---");

        // Retrieve from the HashMap and borrow
        Resource res = manager.getResource("B002");
        if (res != null) {
            res.borrowItem("Senior_Dev_01");
        }
    }
}