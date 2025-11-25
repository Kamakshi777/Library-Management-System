package com.dao;


import java.util.List;

import com.model.Book;

public interface BorrowDAOInterface {
	boolean issueBook(int bookId,int memberId);
	boolean returnBook(int bookId,int memberId);
	List<Book>issuedBooks();
	List<Book>overdueBooks();
	List<Book>availableBooks();
	boolean returnBook(Integer bookId, Integer memberId);
	

}
