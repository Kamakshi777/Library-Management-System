package com.library;



import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import com.service.BorrowService;
 
public class BorrowHandler {
    private static final Logger logger = LoggerFactory.getLogger(BorrowHandler.class);
 
    private final Scanner scanner;
    private final BorrowService borrowService;
 
    public BorrowHandler(Scanner scanner, BorrowService borrowService) {
        this.scanner = scanner;
        this.borrowService = borrowService;
    }
 
    public void issueBook() {
        try {
            int bookId = InputUtils.readInt(scanner, "Enter Book ID: ", false, 0);
            int memberId = InputUtils.readInt(scanner, "Enter Member ID: ", false, 0);
 
            boolean issued = borrowService.issueABook(bookId, memberId);
            if (issued) logger.info("Book issued successfully (Book ID: {}, Member ID: {})", bookId, memberId);
            else logger.error("Failed to issue book (Book ID: {}, Member ID: {})", bookId, memberId);
 
        } catch (Exception e) {
            logger.error("Error issuing book", e);
        }
    }
 
    public void returnBook() {
        try {
            int bookId = InputUtils.readInt(scanner, "Enter Book ID: ", false, 0);
            int memberId = InputUtils.readInt(scanner, "Enter Member ID: ", false, 0);
 
            boolean returned = borrowService.returnABook(bookId, memberId);
            if (returned) logger.info("Book returned successfully (Book ID: {}, Member ID: {})", bookId, memberId);
            else logger.error("Failed to return book (Book ID: {}, Member ID: {})", bookId, memberId);
 
        } catch (Exception e) {
            logger.error("Error returning book", e);
        }
    }
 
    public void showIssuedBooks() {
        logger.info("Fetching issued books...");
        borrowService.issuedBooks();
    }
 
    public void showOverdueBooks() {
        logger.info("Fetching overdue books...");
        borrowService.overdueBooks();
    }
 
    public void showAvailableBooks() {
        logger.info("Fetching available books...");
        borrowService.availableBooks();
    }
}