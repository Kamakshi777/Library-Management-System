package com.dao;

import com.model.Book;
import java.sql.SQLException;
import java.util.List;

public interface BookDAOInterface {
	
	boolean insertBook(Book book) throws SQLException;
	List<Book> getAllBooks() throws SQLException;
	Book getBookById(int id) throws SQLException;
	Book getBookByTitle(String title) throws SQLException;
	boolean updateBook(Book book) throws SQLException;
	boolean deleteBook(int id) throws SQLException;
	
}
