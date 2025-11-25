package com.service;

import com.dao.BookDAO;
import com.dao.BookDAOInterface;
import com.model.Book;

import java.sql.SQLException;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BookService {
	private static final Logger logger = LoggerFactory.getLogger(BookService.class);
    private static BookService instance;
    private final BookDAOInterface bookDAO;

    private BookService(BookDAOInterface bookDAO) {
        this.bookDAO = bookDAO;
    }

    public static BookService getInstance() {
        if (instance == null) {
            instance = new BookService(BookDAO.getInstance()); 
        }
        return instance;
    }



    public boolean addBook(Book book) {
        

        try {
            boolean inserted = bookDAO.insertBook(book);
            if (!inserted) {
                logger.error("Failed to insert book: {}", book);
                return false;
            }
            logger.info("Book added successfully: {}", book);
            return true;
        } catch (SQLException e) {
            logger.error("Error inserting book", e);
            return false;
        }
    }


    public void getAllBooks() {
        try {
            List<Book> books = bookDAO.getAllBooks();

            if (books==null || books.isEmpty()) {
                System.out.println(" No books found.");
            } else {
                System.out.println("\n--- Book List ---");
                for (Book book : books) {
                    System.out.printf("ID: %d, Title: %s, Author: %s, Year: %d, Copies: %d%n",
                            book.getBookId(),
                            book.getTitle(),
                            book.getAuthor(),
                            book.getPublishedYear(),
                            book.getAvailableCopies());
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
            logger.error("Failed to retrieve books.", e);
        }
    }
    
    public Book getBookById(int id) {
        if (id <= 0) {
            logger.warn("Invalid book ID provided: {}", id);
            return null;
        }

        logger.info("Fetching book with ID: {}", id);

        try {
            return bookDAO.getBookById(id);
        } catch (SQLException e) {
            logger.error("Database error while fetching book with ID: {}", id, e);
        } catch (Exception e) {
            logger.error("Unexpected error while fetching book with ID: {}", id, e);
        }

        return null;
    }

    public boolean updateBook(Book book) {
        if (book == null || book.getBookId() <= 0) {
            logger.warn("Invalid book object or ID provided for update: {}", book);
            return false;
        }

        try {
            boolean updated = bookDAO.updateBook(book);
            if (updated) {
                logger.info("Book updated successfully: {}", book);
                return true;
            } else {
                logger.warn("No book found to update with ID: {}", book.getBookId());
                return false;
            }
        } catch (SQLException e) {
            logger.error("Database error while updating book with ID: {}", book.getBookId(), e);
        } catch (Exception e) {
            logger.error("Unexpected error while updating book with ID: {}", book.getBookId(), e);
        }
        return false;
    }
    
    public boolean deleteBook(int id) {
    	if(id<=0 ) {
    		logger.warn("Invalid book id");
    		return false;
    	}
    	try {
            boolean deleted = bookDAO.deleteBook(id);
            if (deleted) {
                logger.info("Book deleted successfully: {}");
                return true;
            } else {
                logger.warn("No book found");
                return false;
            }
        } catch (SQLException e) {
            logger.error("Database error while updating book with ID: {}", e);
        } catch (Exception e) {
            logger.error("Unexpected error while updating book with ID: {}", e);
        }
        return false;
    	
    }

}

    
   
