package com.service;




import com.dao.BookDAO;
import com.dao.BorrowDAO;
import com.dao.MemberDAO;

import com.model.Book;

import com.model.Member;


import java.sql.SQLException;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


    public class BorrowService {
    	private static final Logger logger = LoggerFactory.getLogger(BorrowService.class);

        private static BorrowService instance;

        private final BorrowDAO borrowDAO;
        private final MemberDAO memberDao;
        private final BookDAO bookDAO;
      
        private BorrowService(BorrowDAO borrowDAO, MemberDAO memberDao, BookDAO bookDAO) {
            this.borrowDAO = borrowDAO;
            this.memberDao = memberDao;
            this.bookDAO = bookDAO;
        }

        public static BorrowService getInstance() {
            if (instance == null) {
                instance = new BorrowService( BorrowDAO.getInstance(), MemberDAO.getInstance(), BookDAO.getInstance());
            }
            return instance;
        }

  

 
   


	public boolean issueABook(Integer bookId, Integer memberId) {
        if (bookId == null || bookId <= 0) {
            logger.warn("Invalid book ID provided: {}", bookId);
            return false;
        }

        if (memberId == null || memberId <= 0) {
            logger.warn("Invalid member ID provided: {}", memberId);
            return false;
        }

        logger.info("Attempting to issue book with ID {} to member with ID {}", bookId, memberId);
        
        Member member = null ;
        Book book = null;
		try {
			book = bookDAO.getBookById(bookId);
			member= memberDao.getMemberById(memberId);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
     

        if (member== null || book == null) {
        	logger.warn("there is  no member or book with given id's");
        	return false;
        }
        

        try {
            return borrowDAO.issueBook(bookId, memberId);
        } catch (Exception e) {
            logger.error("Failed to issue book {} to member {}: {}", bookId, memberId, e.getMessage(), e);
            return false;
        }
    }
    
	
	
	public boolean returnABook(Integer bookId, Integer memberId) {
        if (bookId == null || bookId <= 0) {
            logger.warn("Invalid book ID provided: {}", bookId);
            return false;
        }

        if (memberId == null || memberId <= 0) {
            logger.warn("Invalid member ID provided: {}", memberId);
            return false;
        }

        logger.info("Attempting to return book with ID {} to member with ID {}", bookId, memberId);
        
        Member member = null ;
        Book book = null;
		try {
			book = bookDAO.getBookById(bookId);
			member= memberDao.getMemberById(memberId);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.out.println("hello i am here");
		}
     

        if (member== null || book == null) {
        	logger.warn("there is  no member or book with given id's");
        	return false;
        }
        

        try {
            return borrowDAO.returnBook(bookId, memberId);
        } catch (Exception e) {
            logger.error("Failed to return book {} to member {}: {}", bookId, memberId, e.getMessage(), e);
            return false;
        }
    }
	
	
	public void issuedBooks() {
	    List<Book> issuedBooks = borrowDAO.issuedBooks();

	    if (issuedBooks == null || issuedBooks.isEmpty()) {
	    	logger.info("No issued books found.");
	    } else {
	   
	    	logger.info("Issued Books:");
	    	logger.info("-------------");

	    	for (Book book : issuedBooks) {

	    	    if (book != null) {
	    	        logger.info("Book title  : {}", book.getTitle());
	    	        logger.info("Book Author : {}", book.getAuthor());
	    	        logger.info("----------------------------------------------");
	    	    } else {
	    	        logger.warn("No books issued (book object is null)");
	    	    }
	    	}}

	}


	public void overdueBooks() {
	    List<Book> overdueBooks = borrowDAO.overdueBooks();

	    if (overdueBooks == null || overdueBooks.isEmpty()) {
	    	 logger.info("No overdue books found.");
	    } else {
	    	logger.info("overdue Books:");
	    	logger.info("-------------");

	        for (Book book : overdueBooks) {
	      
	            if (book != null ) {
	            	logger.info("Book title  : {} ", book.getTitle());
	            	logger.info("Book Author : {} " , book.getAuthor());
	              
	            	logger.info("----------------------------------------------");
	            } else {
	            	logger.warn("Null book found in overdue books list.");
	            }
	        }}
	    }
	    
	    
	public void availableBooks() {
	    List<Book> availableBooks = borrowDAO.availableBooks();

	    if (availableBooks == null || availableBooks.isEmpty()) {
	        logger.info("No available books found.");
	    } else {
	        logger.info("Available Books:");
	        logger.info("-------------");

	        for (Book book : availableBooks) {
	            if (book != null) {
	                logger.info("Book title  : {}", book.getTitle());
	                logger.info("Book Author : {}", book.getAuthor());
	                logger.info("----------------------------------------------");
	            } else {
	                logger.warn("Null book found in available books list.");
	            }
	        }
	    }
	}

		

		
		
		
		
		
	}
	
	
    
    
    

