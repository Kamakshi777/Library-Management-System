package com.dao;


public class DBConstants {

    // TABLES
    public static final String BOOKS = "BOOKS";
    public static final String MEMBERS = "MEMBERS";
    public static final String BORROW = "BORROW";

    // BOOKS COLUMNS
    public static final String BOOK_ID = "BOOK_ID";
    public static final String TITLE = "TITLE";
    public static final String AUTHOR = "AUTHOR";
    public static final String PUBLISHED_YEAR = "PUBLISHED_YEAR";
    public static final String AVAILABLE_COPIES = "AVAILABLE_COPIES";

    // MEMBERS COLUMNS
    public static final String MEMBER_ID = "MEMBER_ID";
    public static final String NAME = "NAME";
    public static final String EMAIL = "EMAIL";
    public static final String PHONE = "PHONE";

    // BORROW COLUMNS
    public static final String BORROW_DATE = "BORROW_DATE";
    public static final String DUE_DATE = "DUE_DATE";
    public static final String RETURN_DATE = "RETURN_DATE";
}
