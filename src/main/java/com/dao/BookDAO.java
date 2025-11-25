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

public class BookDAO implements BookDAOInterface {

    private static final Logger logger = LoggerFactory.getLogger(BookDAO.class);
    private static BookDAO instance;
    
    private BookDAO() {
    	
    }
    
    public static BookDAO getInstance() {
    	if(instance == null) {
    		instance = new BookDAO();
    	}
    	return instance;
    }
    
    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        return new Book(
            rs.getInt(DBConstants.BOOK_ID),
            rs.getString(DBConstants.TITLE),
            rs.getString(DBConstants.AUTHOR),
            rs.getInt(DBConstants.PUBLISHED_YEAR),
            rs.getInt(DBConstants.AVAILABLE_COPIES)
        );
    }
    @Override
    public boolean insertBook(Book book) {
       
       

        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);

            logger.info("[DAO] Checking for existing book...");

            try (PreparedStatement checkStmt = conn.prepareStatement(SQLQueries.CHECK_BOOK_EXISTENCE)) {
                checkStmt.setString(1, book.getTitle());
                checkStmt.setString(2, book.getAuthor());

                try (ResultSet rs = checkStmt.executeQuery()) {
                    if (rs.next()) {
                        int existingBookId = rs.getInt(DBConstants.BOOK_ID);
                        int existingCopies = rs.getInt(DBConstants.AVAILABLE_COPIES);
                        logger.info("[DAO] Book exists: id={}, copies={}", existingBookId, existingCopies);

                        try (PreparedStatement updateStmt = conn.prepareStatement(SQLQueries.UPDATE_BOOK_COPIES)) {
                            updateStmt.setInt(1, book.getAvailableCopies());
                            updateStmt.setInt(2, existingBookId);

                            int updated = updateStmt.executeUpdate();
                            logger.info("[DAO] Update executed, rows updated: {}", updated);
                            if (updated == 0) {
                                conn.rollback();
                                return false;
                            }
                        }
                    } else {
                        logger.info("[DAO] No existing book found, inserting new book...");

                        try (PreparedStatement insertStmt = conn.prepareStatement(SQLQueries.INSERT_BOOK)) {
                            insertStmt.setString(1, book.getTitle());
                            insertStmt.setString(2, book.getAuthor());
                            insertStmt.setInt(3, book.getPublishedYear());
                            insertStmt.setInt(4, book.getAvailableCopies());

                            int inserted = insertStmt.executeUpdate();
                            logger.info("[DAO] Insert executed, rows inserted: {}", inserted);
                            if (inserted == 0) {
                                conn.rollback();
                                return false;
                            }
                        }
                    }
                }
            }

            conn.commit();
            logger.info("[DAO] Transaction committed successfully.");
            return true;

        } catch (SQLException e) {
            logger.error("[DAO] SQL Exception occurred", e);
            return false;
        }
    }


	@Override
	public List<Book> getAllBooks() throws SQLException {
		
	    List<Book> books = new ArrayList<>();

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(SQLQueries.SELECT_ALL_BOOKS);
	         ResultSet rs = stmt.executeQuery()) {

	        while (rs.next()) {
	          
	            books.add( mapResultSetToBook(rs));
	        } 
	    }

	    return books;
	}
	


    
	@Override
	public Book getBookById(int id) throws SQLException {
	
	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement stmt = conn.prepareStatement(SQLQueries.BOOK_EXISTENCE_BY_ID)) {
	         
	        stmt.setInt(1, id);  

	        try (ResultSet rs = stmt.executeQuery()) {
	            if (rs.next()) {
	                return  mapResultSetToBook(rs);
	            }
	        }
	    }
	    return null;
	}


	public boolean updateBook(Book book) throws SQLException {
       
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.UPDATE_BOOK)) {

            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getAuthor());
            stmt.setInt(3, book.getPublishedYear());
            stmt.setInt(4, book.getAvailableCopies());
            stmt.setInt(5, book.getBookId());

            return stmt.executeUpdate() > 0;
        }
    }

    public boolean deleteBook(int id) throws SQLException {
    
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.DELETE_BOOK)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        }
    }


	
	public Book getBookByTitle(String title) throws SQLException {
		// TODO Auto-generated method stub
		
		    
		    try (Connection conn = DBConnection.getConnection();
		         PreparedStatement stmt = conn.prepareStatement(SQLQueries.GET_BOOK_BY_TITLE)) {
		         
		        stmt.setString(1, title);  

		        try (ResultSet rs = stmt.executeQuery()) {
		            if (rs.next()) {
		                return mapResultSetToBook(rs);
		            }
		        }
		    }
		    return null;
	
	}





}

