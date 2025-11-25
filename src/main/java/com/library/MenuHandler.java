package com.library;


import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import com.service.BookService;
import com.service.MemberService;
import com.service.BorrowService;
 
public class MenuHandler {
    private static final Logger logger = LoggerFactory.getLogger(MenuHandler.class);
 
    private final BookHandler bookHandler;
    private final MemberHandler memberHandler;
    private final BorrowHandler borrowHandler;
 
    public MenuHandler(Scanner scanner, BookService bookService, MemberService memberService, BorrowService borrowService) {
        this.bookHandler = new BookHandler(scanner, bookService);
        this.memberHandler = new MemberHandler(scanner, memberService);
        this.borrowHandler = new BorrowHandler(scanner, borrowService);
    }
 
    public void showMenu() {
        System.out.println("\n--- Library Management Menu ---");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Get Book By ID");
        System.out.println("4. Update Book By ID");
        System.out.println("5. Delete Book By ID");
        System.out.println("6. Add Member");
        System.out.println("7. View All Members");
        System.out.println("8. Get Member By Name");
        System.out.println("9. Update Member By Name");
        System.out.println("10. Delete Member By Name");
        System.out.println("11. Issue Book");
        System.out.println("12. Return Book");
        System.out.println("13. Issued Books");
        System.out.println("14. Overdue Books");
        System.out.println("15. Available Books");
        System.out.println("16. Exit");
        System.out.print("Enter your choice: ");
    }
 
    public boolean handleChoice(String choice) {
        switch (choice) {
            case "1" -> bookHandler.addBook();
            case "2" -> bookHandler.viewAllBooks();
            case "3" -> bookHandler.getBookById();
            case "4" -> bookHandler.updateBook();
            case "5" -> bookHandler.deleteBook();
            case "6" -> memberHandler.addMember();
            case "7" -> memberHandler.viewAllMembers();
            case "8" -> memberHandler.getMemberByName();
            case "9" -> memberHandler.updateMember();
            case "10" -> memberHandler.deleteMember();
            case "11" -> borrowHandler.issueBook();
            case "12" -> borrowHandler.returnBook();
            case "13" -> borrowHandler.showIssuedBooks();
            case "14" -> borrowHandler.showOverdueBooks();
            case "15" -> borrowHandler.showAvailableBooks();
            case "16" -> {
                logger.info("Exiting the menu...");
                return false;
            }
            default -> logger.warn("Invalid choice entered: {}", choice);
        }
        return true;
    }
}