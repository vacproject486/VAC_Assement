package vac_project;

import java.util.ArrayList;

public class Library {

    // List to store books
    private ArrayList<String> books;

    // Constructor
    public Library() {
        books = new ArrayList<>();
    }

    // Method to add a book
    public void addBook(String bookName) {
        books.add(bookName);
        System.out.println(bookName + " added to the library.");
    }
    
    // Method to display all books
    public void showBooks() {
        System.out.println("Books in the library:");
        for (String book : books) {
            System.out.println("- " + book);
        }
    }

    public static void main(String[] args) {
        // Create library object
        Library myLibrary = new Library();

        // Add books
        myLibrary.addBook("Harry Potter");
        myLibrary.addBook("The Alchemist");

        // Show books
        myLibrary.showBooks();
    }
}

