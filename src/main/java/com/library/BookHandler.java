package com.library;

import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import com.model.Book;
import com.service.BookService;
 
public class BookHandler {
    private static final Logger logger = LoggerFactory.getLogger(BookHandler.class);
 
    private final Scanner scanner;
    private final BookService bookService;
 
    public BookHandler(Scanner scanner, BookService bookService) {
        this.scanner = scanner;
        this.bookService = bookService;
    }
 
    public void addBook() {
        try {
            String title = InputUtils.readString(scanner, "Enter Title: ", false).toLowerCase();
            String author = InputUtils.readString(scanner, "Enter Author: ", false).toLowerCase();
            int year = InputUtils.readInt(scanner, "Enter Published Year: ", false, 0);
            int copies = InputUtils.readInt(scanner, "Enter Available Copies: ", false, 0);
 
            Book book = new Book(title, author, year, copies);
            boolean success = bookService.addBook(book);
            if (success) logger.info("Book added successfully: {}", book);
            else logger.error("Failed to add book: {}", book);
 
        } catch (Exception e) {
            logger.error("Error adding book", e);
        }
    }
 
    public void viewAllBooks() {
        bookService.getAllBooks();
    }
 
    public void getBookById() {
        try {
            int id = InputUtils.readInt(scanner, "Enter Book ID: ", false, 0);
            Book book = bookService.getBookById(id);
            if (book != null) {
                System.out.printf("ID: %d, Title: %s, Author: %s, Year: %d, Copies: %d%n",
                        book.getBookId(), book.getTitle(), book.getAuthor(),
                        book.getPublishedYear(), book.getAvailableCopies());
            } else {
                logger.info("No book found with ID: {}", id);
            }
        } catch (Exception e) {
            logger.error("Error fetching book by ID", e);
        }
    }
 
    public void updateBook() {
        try {
            int id = InputUtils.readInt(scanner, "Enter Book ID to update: ", false, 0);
            Book existing = bookService.getBookById(id);
 
            if (existing == null) {
                logger.warn("No book found with ID: {}", id);
                return;
            }
 
            String title = InputUtils.readString(scanner, "Enter Title (leave blank to keep current): ", true);
            String author = InputUtils.readString(scanner, "Enter Author (leave blank to keep current): ", true);
            int year = InputUtils.readInt(scanner, "Enter Published Year (leave blank to keep current): ", true, existing.getPublishedYear());
            int copies = InputUtils.readInt(scanner, "Enter Available Copies (leave blank to keep current): ", true, existing.getAvailableCopies());
 
            Book updated = new Book(id,
                    title.isBlank() ? existing.getTitle() : title,
                    author.isBlank() ? existing.getAuthor() : author,
                    year,
                    copies);
 
            boolean success = bookService.updateBook(updated);
            if (success) logger.info("Book updated successfully: {}", updated);
            else logger.error("Failed to update book: {}", updated);
 
        } catch (Exception e) {
            logger.error("Error updating book", e);
        }
    }
 
    public void deleteBook() {
        try {
            int id = InputUtils.readInt(scanner, "Enter Book ID: ", false, 0);
            Book book = bookService.getBookById(id);
            if (book != null) {
                bookService.deleteBook(id);
                logger.info("Book deleted: {}", id);
            } else {
                logger.warn("No book found with ID: {}", id);
            }
        } catch (Exception e) {
            logger.error("Error deleting book", e);
        }
    }
}