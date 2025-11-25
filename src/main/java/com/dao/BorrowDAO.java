package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.library.DBConnection;
import com.model.Book;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BorrowDAO {

    private static final Logger logger = LoggerFactory.getLogger(BorrowDAO.class);
    private static BorrowDAO instance;
    
    private BorrowDAO() {
    	
    }
    
    
    public static BorrowDAO  getInstance() {
    	if(instance == null) {
    		instance = new BorrowDAO();
    	}
    	return instance;
    }
    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        
        int bookId = rs.getInt(DBConstants.BOOK_ID);
        String title = rs.getString(DBConstants.TITLE);
        String author = rs.getString(DBConstants.AUTHOR);
        int publishedYear = rs.getInt(DBConstants.PUBLISHED_YEAR);
        int availableCopies = rs.getInt(DBConstants.AVAILABLE_COPIES);

    
        System.out.println("Mapping Book from ResultSet:");
        System.out.println("  Book ID        : " + bookId);
        System.out.println("  Title          : " + title);
        System.out.println("  Author         : " + author);
        System.out.println("  Published Year : " + publishedYear);
        System.out.println("  Available Copies: " + availableCopies);

       
        return new Book(bookId, title, author, publishedYear, availableCopies);
    }

    
    public boolean issueBook(int bookId, int memberId) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);


            try (PreparedStatement activeCheckStmt = conn.prepareStatement(SQLQueries.CHECK_ACTIVE_BORROW)) {
                activeCheckStmt.setInt(1, memberId);
                activeCheckStmt.setInt(2, bookId);
                try (ResultSet rs = activeCheckStmt.executeQuery()) {
                    if (rs.next()) {
                        logger.warn("Member {} has already borrowed book {} and hasn't returned it.", memberId, bookId);
                        return false;
                    }
                }
            }

            
            try (PreparedStatement checkStmt = conn.prepareStatement(SQLQueries.CHECK_BOOK_AVAILABILITY)) {
                checkStmt.setInt(1, bookId);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        int available = rs.getInt("AVAILABLE_COPIES");
                        if (available <= 0) {
                            logger.info("Book {} is not available for issuing.", bookId);
                            return false;
                        }
                    } else {
                        logger.info("Book {} not found in BOOKS table.", bookId);
                        return false;
                    }
                }
            }

            
            try (PreparedStatement insertStmt = conn.prepareStatement(SQLQueries.INSERT_BORROW)) {
                insertStmt.setInt(1, memberId);
                insertStmt.setInt(2, bookId);
                int rowsInserted = insertStmt.executeUpdate();
                if (rowsInserted == 0) {
                    conn.rollback();
                    logger.error("Failed to insert borrow record for book {} and member {}", bookId, memberId);
                    return false;
                }
            }

            try (PreparedStatement updateStmt = conn.prepareStatement(SQLQueries.DECREMENT_BOOK_COPY)) {
                updateStmt.setInt(1, bookId);
                int rowsUpdated = updateStmt.executeUpdate();
                if (rowsUpdated == 0) {
                    conn.rollback();
                    logger.error("Failed to decrement available copies for book {}", bookId);
                    return false;
                }
            }

            conn.commit();
            logger.info("Book {} successfully issued to member {}", bookId, memberId);
            return true;

        } catch (SQLException e) {
            logger.error("Error issuing book {} to member {}", bookId, memberId, e);
            return false;
        }
    }

    public boolean returnBook(Integer bookId, Integer memberId) {
        


        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            try (PreparedStatement checkStmt = conn.prepareStatement(SQLQueries.CHECK_ACTIVE_BORROW)) {
                checkStmt.setInt(1, bookId);
                checkStmt.setInt(2, memberId);
                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (!rs.next()) {
                        logger.warn("No active borrow record found for book {} and member {}", bookId, memberId);
                        conn.rollback();
                        return false;
                    }
                }
            }

            try (PreparedStatement updateBorrowStmt = conn.prepareStatement(SQLQueries.RETURN_BOOK)) {
                updateBorrowStmt.setInt(1, bookId);
                updateBorrowStmt.setInt(2, memberId);
                updateBorrowStmt.executeUpdate();
            }

            try (PreparedStatement updateBookStmt = conn.prepareStatement(SQLQueries.INCREMENT_BOOK_COPY)) {
                updateBookStmt.setInt(1, bookId);
                updateBookStmt.executeUpdate();
            }

            conn.commit();
            logger.info("Book {} returned by member {} and inventory updated.", bookId, memberId);
            return true;

        } catch (SQLException e) {
            logger.error("Error while returning book {} by member {}", bookId, memberId, e);
            return false;
        }
    }
    public List<Book> issuedBooks() {
   



        List<Book> bookList = new ArrayList<>();

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement stmt = con.prepareStatement(SQLQueries.ISSUED_BOOKS);
            ResultSet rs = stmt.executeQuery()
        ) {
            while (rs.next()) {
                
                bookList.add(mapResultSetToBook(rs) );
            }
        } catch (SQLException e) {
            e.printStackTrace(); 
        }

        return bookList;
    }
    
    public List<Book>  overdueBooks(){
    	
    	
    	List<Book> overdueList =  new ArrayList<>();
    	   try (
    	            Connection con = DBConnection.getConnection();
    	            PreparedStatement stmt = con.prepareStatement(SQLQueries.OVERDUE_BOOKS);
    	            ResultSet rs = stmt.executeQuery()
    	        ) {
    	            while (rs.next()) {
    	             
    	                overdueList.add(mapResultSetToBook(rs) );
    	            }
    	        } catch (SQLException e) {
    	            e.printStackTrace(); 
    	        }

    	return overdueList;
    }
    
    public List<Book> availableBooks() {
        

        List<Book> availableBooksList = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement stmt = con.prepareStatement(SQLQueries.SELECT_AVAILABLE_BOOKS);
             ResultSet res = stmt.executeQuery()) {

            while (res.next()) {
            	
                availableBooksList.add(mapResultSetToBook(res) );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return availableBooksList;
    }


    
    
    
}
