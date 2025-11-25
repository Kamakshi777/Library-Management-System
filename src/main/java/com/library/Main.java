package com.library;


import java.util.Scanner;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;



import com.service.BookService;
import com.service.BorrowService;
import com.service.MemberService;

//public class Main {
//
//    private static final Logger logger = LoggerFactory.getLogger(Main.class);
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        
//        BookService bookService = BookService.getInstance();
//        MemberService memberService = MemberService.getInstance();
//        BorrowService borrowService = BorrowService.getInstance();
//
//        boolean running = true;
//
//      
//
//
//        while (running) {
//        	System.out.println("\n Library Management Menu ");
//        	System.out.println("1. Add Book");
//        	System.out.println("2. View All Books");
//        	System.out.println("3. Get Book By ID");
//        	System.out.println("4. update Book By Id ");
//        	System.out.println("5. delete Book By Id ");
//        	System.out.println("6. Add Member");
//        	System.out.println("7. View All Members");
//        	System.out.println("8. Get Member By Name");
//        	System.out.println("9. update Member By Name ");
//        	System.out.println("10. delete Member By Name ");
//        	System.out.println("11. issue book ");
//        	System.out.println("12. return book ");
//        	System.out.println("13. issued books ");
//        	System.out.println("14. overdue books ");
//        	System.out.println("15. available books ");
//        	System.out.println("16. Exit");
//        	System.out.println("Enter your choice: ");
//            String choice = scanner.nextLine().trim();
//
//            switch (choice) {
//            case "1" -> {
//                while (true) {
//                    try {
//                        logger.info("Starting book input process.");
//
//                        System.out.print("Enter Title: ");
//                        String title = scanner.nextLine().trim().toLowerCase();
//
//                        System.out.print("Enter Author: ");
//                        String author = scanner.nextLine().trim().toLowerCase();
//
//                        if (title.isBlank() || author.isBlank()) {
//                            throw new IllegalArgumentException("Book title and author cannot be empty.");
//                        }
//
//                        System.out.print("Enter Published Year: ");
//                        int year = Integer.parseInt(scanner.nextLine().trim());
//
//                        System.out.print("Enter Available Copies: ");
//                        int copies = Integer.parseInt(scanner.nextLine().trim());
//
//                        if (year <= 0 || copies < 0) {
//                            logger.warn("Invalid input: year <= 0 or copies < 0");
//                            System.out.println("Invalid input. Please try again.");
//                            continue;
//                        }
//
//                        Book book = new Book(title, author, year, copies);
//                        boolean success = bookService.addBook(book);
//
//                        if (success) {
//                            logger.info("Book added successfully: {}", book);
//                           
//                        } else {
//                            logger.error("Failed to add book to the database: {}", book);
//                            
//                        }
//
//                        break;
//
//                    } catch (NumberFormatException e) {
//                        logger.warn("Invalid number format entered.", e);
//                        System.out.println("Please enter valid numbers for year and copies.");
//                    } catch (IllegalArgumentException e) {
//                        logger.warn("Validation failed: {}", e.getMessage());
//                        System.out.println(e.getMessage());
//                    } catch (Exception e) {
//                        logger.error("Unexpected error occurred while adding book.", e);
//                        System.out.println("An unexpected error occurred. Please try again later.");
//                        break;
//                    }
//                }
//            }
//
//
//                case "2" -> {
//                    logger.info("Fetching all books from database...");
//                    bookService.getAllBooks();
//                }
//
//                case "3" -> {
//                	logger.info("Enter Book ID: ");
//                    try {
//                        String input = scanner.nextLine().trim();
//                        int id = Integer.parseInt(input);
//
//                        Book book = bookService.getBookById(id);
//
//                        if (book != null) {
//                            System.out.printf("ID: %d, Title: %s, Author: %s, Year: %d, Copies: %d%n",
//                                    book.getBookId(),
//                                    book.getTitle(),
//                                    book.getAuthor(),
//                                    book.getPublishedYear(),
//                                    book.getAvailableCopies());
//                        } else {
//                            logger.info("No book found with ID: {}", id);
//                        }
//
//                    } catch (NumberFormatException e) {
//                        logger.warn("Invalid input. Please enter a valid integer for book ID.", e);
//                    } catch (Exception e) {
//                        logger.error("Unexpected error while fetching book by ID.", e);
//                    }
//                }
//
//                case "4" -> {
//                	try {
//                		logger.info("Enter Book ID to update: ");
//                	    int id = Integer.parseInt(scanner.nextLine().trim());
//
//                	    Book existingBook = bookService.getBookById(id);
//                	    if (existingBook == null) {
//                	        logger.warn("No book found with ID: {}", id);
//                	        break;
//                	    }
//
//                	    logger.info("Updating book with ID: {}", id);
//                	    logger.info("Leave input blank to keep the current value.");
//
//                	    logger.info("Enter Title: ");
//                	    String titleInput = scanner.nextLine().trim().toLowerCase();
//                	    String title = titleInput.isBlank() ? existingBook.getTitle() : titleInput;
//
//                	    logger.info("Enter Author: ");
//                	    String authorInput = scanner.nextLine().trim().toLowerCase();
//                	    String author = authorInput.isBlank() ? existingBook.getAuthor() : authorInput;
//
//                	    logger.info("Enter Published Year: ");
//                	    String yearInput = scanner.nextLine().trim();
//                	    int year = yearInput.isBlank() ? existingBook.getPublishedYear() : Integer.parseInt(yearInput);
//
//                	    logger.info("Enter Available Copies: ");
//                	    String copiesInput = scanner.nextLine().trim();
//                	    int copies = copiesInput.isBlank() ? existingBook.getAvailableCopies() : Integer.parseInt(copiesInput);
//
//                	    Book updatedBook = new Book(id, title, author, year, copies);
//
//                	    boolean success = bookService.updateBook(updatedBook);
//                	    if (success) {
//                	        logger.info("Book updated successfully: {}", updatedBook);
//                	    } else {
//                	        logger.error(" Failed to update the book: {}", updatedBook);
//                	    }
//
//                	    break;
//
//                	} catch (NumberFormatException e) {
//                	    logger.warn("Invalid number format entered.", e);
//                	} catch (IllegalArgumentException e) {
//                	    logger.warn("Validation failed: {}", e.getMessage());
//                	} catch (Exception e) {
//                	    logger.error("Unexpected error occurred while updating book.", e);
//                	    break;
//                	}
//
//                       
//                   
//                }
//                case "5" -> {
//                	logger.info("Enter Book ID: ");
//                    try {
//                        String input = scanner.nextLine().trim();
//                        int id = Integer.parseInt(input);
//
//                        Book book = bookService.getBookById(id);
//
//                        if (book != null) {
//                            bookService.deleteBook(id);
//                        } else {
//                            logger.info("No book found with ID: {}", id);
//                        }
//
//                    } catch (NumberFormatException e) {
//                        logger.warn("Invalid input. Please enter a valid integer for book ID.", e);
//                    } catch (Exception e) {
//                        logger.error("Unexpected error while fetching book by ID.", e);
//                    }
//                   
//                }
//                case "6" -> {
//                
//                	 try {
//                		 logger.info("Enter Name: ");
//                         String name = scanner.nextLine().trim().toLowerCase();
//                         System.out.print("Enter Email: ");
//                         String email = scanner.nextLine().trim().toLowerCase();
//                         logger.info("Enter phone number: ");
//                         String pn = scanner.nextLine().trim();
//
//                         Member existingMember = memberService.getMemberByName(name);
//
//                         if (existingMember != null) {
//                             logger.info("Member with name '{}' already exists: {}", name, existingMember);
//                         } else {
//                             
//                             Member newMember = new Member(name, email, pn);
//                             boolean success = memberService.addMember(newMember);
//
//                             if (success) {
//                                 logger.info("New member added successfully: {}", newMember);
//                             } else {
//                                 logger.error("Failed to add new member: {}", newMember);
//                             }
//                         }
//
//
//                         
//                     } catch (InputMismatchException e) {
//                         logger.warn("Invalid input.");
//                     } catch (Exception e) {
//                         logger.error("Unexpected error while fetching book by ID.", e);
//                     }
//                	
//                }
//                case "7" -> {
//                	logger.info("Fetching all members from database...");
//                    memberService.getAllMembers();
//                }
//                case "8" -> {
//                    System.out.print("Enter Name: ");
//                    String name = scanner.nextLine().trim().toLowerCase();
//
//                    if (name.isBlank()) {
//                        logger.warn("Empty name provided. Please enter a valid name.");
//                        continue;
//                    }
//
//                    try {
//                        Member member = memberService.getMemberByName(name);
//
//                        if (member != null) {
//                            System.out.printf("Member found: ID: %d, Name: %s, Email: %s, Phone: %s%n",
//                                    member.getMemberId(),
//                                    member.getName(),
//                                    member.getEmail(),
//                                    member.getPhone());
//                        } else {
//                            logger.info("No member found with name: {}", name);
//                        }
//
//                    } catch (Exception e) {
//                        logger.error("Unexpected error while fetching member by name '{}'.", name, e);
//                    }
//                }
//                case "9" -> {
//                	try {
//                		logger.info("Enter Member name to update: ");
//                	    String name = scanner.nextLine().trim().toLowerCase();
//
//                	    Member existingMember = memberService.getMemberByName(name);
//                	    if (existingMember  == null) {
//                	        logger.warn("No member found with ID: {}");
//                	        break;
//                	    }
//
//                	    logger.info("Updating member: {}");
//                	    logger.info("Leave input blank to keep the current value.");
//
//                	    logger.info("Enter Updated Name : ");
//                	    String  nameInput = scanner.nextLine().trim().toLowerCase();
//                	    String  name2 = nameInput.isBlank() ? existingMember.getName() : nameInput;
//
//                	    logger.info("Enter Email: ");
//                	    String EmailInput = scanner.nextLine().trim().toLowerCase();
//                	    String Email = EmailInput.isBlank() ? existingMember.getEmail() : EmailInput;
//
//                	    logger.info("Enter Phone: ");
//                	    String phoneInput = scanner.nextLine().trim();
//                	    String phone =phoneInput.isBlank() ? existingMember.getPhone() : phoneInput;
//
//                	    
//
//                	    Member updatedMember = new Member(name2,Email,phone);
//
//                	    boolean success = memberService.updateMember( existingMember,updatedMember);
//                	    if (success) {
//                	        logger.info("Member updated successfully: {}",updatedMember);
//                	    } else {
//                	        logger.error(" Failed to update Member: {}");
//                	    }
//
//                	    break;
//
//                	} catch (NumberFormatException e) {
//                	    logger.warn("Invalid number format entered.", e);
//                	} catch (IllegalArgumentException e) {
//                	    logger.warn("Validation failed: {}", e.getMessage());
//                	} catch (Exception e) {
//                	    logger.error("Unexpected error occurred while updating book.", e);
//                	    break;
//                	}
//
//                	
//                }
//                case "10" ->{
//                	logger.info("Enter member name: ");
//                    try {
//                        String name = scanner.nextLine().trim().toLowerCase();
//                      
//                        Member member = memberService.getMemberByName(name);
//
//                        if (member != null) {
//                            memberService.deleteMember(name);
//                        } else {
//                            logger.info("No member found with name: {}",name);
//                        }
//
//                    } catch (NumberFormatException e) {
//                        logger.warn("Invalid input. Please enter a valid integer for book ID.", e);
//                    } catch (Exception e) {
//                        logger.error("Unexpected error while fetching book by ID.", e);
//                    }
//                }
//                case "11" ->{
//                	logger.info("enter book_id");
//                	Integer book_id =  scanner.nextInt();
//                	logger.info("enter member_id");
//                	Integer member_id = scanner.nextInt();
//                	boolean issued = borrowService.issueABook(book_id, member_id);
//                	if (issued) {
//               	        logger.info("issued successfully");
//               	    } else {
//               	        logger.error(" Failed to  issued");
//               	    }
//                	
//                }
//                case  "12" ->{
//                	logger.info("enter book_id");
//                	Integer book_id =  scanner.nextInt();
//                	logger.info("enter member_id");
//                	Integer member_id = scanner.nextInt();
//                	boolean issued = borrowService.returnABook(book_id, member_id);
//                	if (issued) {
//               	        logger.info(" returned successfully");
//               	    } else {
//               	        logger.error(" Failed to return");
//               	    }
//            
//                }
//                
//                case "13" ->{
//                	logger.info("issued boooks");
//                	borrowService.issuedBooks();
//                }
//                
//                case "14" ->{
//                	logger.info("overdue books");
//                	borrowService.overdueBooks();
//                }
//                
//                case "15" ->{
//                	logger.info("available books");
//                	borrowService.availableBooks();
//                }
//                
//                case "16" ->{
//                	logger.info("Exiting the menu...");
//                    running = false;
//                }
//                default -> logger.warn("Invalid choice entered: {}", choice);
//            }
//        }
//
//        scanner.close();
//    }
//}



 
public class Main {
    private static final Logger logger = LoggerFactory.getLogger(Main.class);
 
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
 
        BookService bookService = BookService.getInstance();
        MemberService memberService = MemberService.getInstance();
        BorrowService borrowService = BorrowService.getInstance();
 
        MenuHandler menuHandler = new MenuHandler(scanner, bookService, memberService, borrowService);
 
        boolean running = true;
        while (running) {
            menuHandler.showMenu();
            String choice = scanner.nextLine().trim();
            running = menuHandler.handleChoice(choice);
        }
 
        scanner.close();
        logger.info("Application closed.");
    }
}
