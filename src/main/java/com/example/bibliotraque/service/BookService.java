package com.example.bibliotraque.service;

import com.example.bibliotraque.model.Book;
import java.util.List;

public class BookService {

    public BookService() {}

    public void addBook(Book book) {
        // Logic to add the book to a data store (e.g., database, in-memory list)
    }
    public List<Book> getAllBooks() {
        // Logic to retrieve all books from the data store
        return null; // Placeholder return statement
    }
    public Book getBookByTitle(String title) {
        // Logic to retrieve a book by its title from the data store
        return null; // Placeholder return statement
    }
     public void updateBook(Book book) {
        // Logic to update the book details in the data store
     }
     
     public void deleteBook(String title) {
        // Logic to delete the book from the data store by its title
     }

}
