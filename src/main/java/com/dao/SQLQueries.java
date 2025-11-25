package com.dao;



import static com.dao.DBConstants.*;

public class SQLQueries {

    // ---------- BOOK QUERIES ----------
	
	
	public static final String BOOK_EXISTENCE_BY_ID = "SELECT * FROM " + BOOKS + " WHERE "+ BOOK_ID+ " = ?";
    
    public static final String CHECK_BOOK_EXISTENCE =
            "SELECT " + BOOK_ID + ", " + AVAILABLE_COPIES +
            " FROM " + BOOKS +
            " WHERE " + TITLE + " = ? AND " + AUTHOR + " = ?";

    public static final String UPDATE_BOOK_COPIES =
            "UPDATE " + BOOKS +
            " SET " + AVAILABLE_COPIES + " = " + AVAILABLE_COPIES + " + ?" +
            " WHERE " + BOOK_ID + " = ?";

    public static final String INSERT_BOOK =
            "INSERT INTO " + BOOKS +
            " (" + BOOK_ID + ", " + TITLE + ", " + AUTHOR + ", " + PUBLISHED_YEAR + ", " + AVAILABLE_COPIES + ")" +
            " VALUES (BOOK_SEQ.NEXTVAL, ?, ?, ?, ?)";

    public static final String SELECT_ALL_BOOKS =
            "SELECT * FROM " + BOOKS + " ORDER BY " + BOOK_ID + " ASC";

    public static final String GET_BOOK_BY_ID =
            "SELECT * FROM " + BOOKS + " WHERE " + BOOK_ID + " = ?";

    public static final String GET_BOOK_BY_TITLE =
            "SELECT * FROM " + BOOKS + " WHERE " + TITLE + " = ?";

    public static final String UPDATE_BOOK =
            "UPDATE " + BOOKS +
            " SET " + TITLE + " = ?, " + AUTHOR + " = ?, " + PUBLISHED_YEAR + " = ?, " + AVAILABLE_COPIES + " = ?" +
            " WHERE " + BOOK_ID + " = ?";

    public static final String DELETE_BOOK =
            "DELETE FROM " + BOOKS + " WHERE " + BOOK_ID + " = ?";

    public static final String SELECT_AVAILABLE_BOOKS =
            "SELECT * FROM " + BOOKS + " WHERE " + AVAILABLE_COPIES + " > 0";


    // ---------- BORROW QUERIES ----------
    public static final String CHECK_ACTIVE_BORROW =
            "SELECT 1 FROM " + BORROW +
            " WHERE " + MEMBER_ID + " = ? AND " + BOOK_ID + " = ? AND " + RETURN_DATE + " IS NULL";

    public static final String CHECK_BOOK_AVAILABILITY =
            "SELECT " + AVAILABLE_COPIES + " FROM " + BOOKS + " WHERE " + BOOK_ID + " = ?";

    public static final String INSERT_BORROW =
            "INSERT INTO " + BORROW +
            " (" + MEMBER_ID + ", " + BOOK_ID + ", " + BORROW_DATE + ", " + DUE_DATE + ")" +
            " VALUES (?, ?, SYSDATE, SYSDATE + 14)";

    public static final String DECREMENT_BOOK_COPY =
            "UPDATE " + BOOKS + " SET " + AVAILABLE_COPIES + " = " + AVAILABLE_COPIES + " - 1 WHERE " + BOOK_ID + " = ?";

    public static final String CHECK_BORROW_RECORD_BEFORE_RETURN =
            "SELECT 1 FROM " + BORROW +
            " WHERE " + BOOK_ID + " = ? AND " + MEMBER_ID + " = ? AND " + RETURN_DATE + " IS NULL";

    public static final String RETURN_BOOK =
            "UPDATE " + BORROW +
            " SET " + RETURN_DATE + " = SYSDATE" +
            " WHERE " + BOOK_ID + " = ? AND " + MEMBER_ID + " = ? AND " + RETURN_DATE + " IS NULL";

    public static final String INCREMENT_BOOK_COPY =
            "UPDATE " + BOOKS + " SET " + AVAILABLE_COPIES + " = " + AVAILABLE_COPIES + " + 1 WHERE " + BOOK_ID + " = ?";

    public static final String ISSUED_BOOKS =
    	    "SELECT b." + BOOK_ID + 
    	    ", bk." + TITLE + 
    	    ", bk." + AUTHOR + 
    	    ", bk." + AVAILABLE_COPIES + 
    	    ", bk." + PUBLISHED_YEAR +   
    	    " FROM " + BORROW + " b JOIN " + BOOKS + " bk ON b." + BOOK_ID + " = bk." + BOOK_ID +
    	    " WHERE b." + RETURN_DATE + " IS NULL" +
    	    " GROUP BY b." + BOOK_ID + ", bk." + TITLE + ", bk." + AUTHOR + ", bk." + AVAILABLE_COPIES + ", bk." + PUBLISHED_YEAR;


    public static final String OVERDUE_BOOKS =
            "SELECT DISTINCT b." + BOOK_ID + ", bk." + TITLE + ", bk." + AUTHOR + ", bk." + AVAILABLE_COPIES +
            " FROM " + BORROW + " b JOIN " + BOOKS + " bk ON b." + BOOK_ID + " = bk." + BOOK_ID +
            " WHERE b." + RETURN_DATE + " IS NULL AND b." + DUE_DATE + " < SYSDATE";


    // ---------- MEMBER QUERIES ----------
    public static final String INSERT_MEMBER =
            "INSERT INTO " + MEMBERS +
            " (" + MEMBER_ID + ", " + NAME + ", " + EMAIL + ", " + PHONE + ")" +
            " VALUES (MEMBER_SEQ.NEXTVAL, ?, ?, ?)";

    public static final String SELECT_ALL_MEMBERS =
            "SELECT * FROM " + MEMBERS + " ORDER BY " + MEMBER_ID + " ASC";

    public static final String GET_MEMBER_BY_NAME =
            "SELECT * FROM " + MEMBERS + " WHERE LOWER(" + NAME + ") = ?";

    public static final String GET_MEMBER_BY_ID =
            "SELECT * FROM " + MEMBERS + " WHERE " + MEMBER_ID + " = ?";

    public static final String DELETE_MEMBER =
            "DELETE FROM " + MEMBERS + " WHERE LOWER(" + NAME + ") = ?";

    public static final String CHECK_DUPLICATE_EMAIL_OR_PHONE =
            "SELECT 1 FROM " + MEMBERS + " WHERE (" + EMAIL + " = ? OR " + PHONE + " = ?)";

    public static final String CHECK_DUPLICATE_WITH_EXCLUSION =
            "SELECT 1 FROM " + MEMBERS + " WHERE (" + EMAIL + " = ? OR " + PHONE + " = ?) AND " + MEMBER_ID + " != ?";

    public static final String UPDATE_MEMBER =
            "UPDATE " + MEMBERS +
            " SET " + EMAIL + " = ?, " + PHONE + " = ?, " + NAME + " = ?" +
            " WHERE LOWER(" + NAME + ") = ?";
}
