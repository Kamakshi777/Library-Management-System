package com.model;

public class Book {
    private String title;
    private String author;
    private int publishedYear;
    private int availableCopies;
	private int bookId;

    public Book() {}

    public Book( String title, String author, int publishedYear, int availableCopies) {
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.availableCopies = availableCopies;
    }
    
    public Book(int bookId, String title, String author, int publishedYear, int availableCopies) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.publishedYear = publishedYear;
        this.availableCopies = availableCopies;
    }
    // Getters and setters
  

    public int getBookId() {
        return bookId;
    }
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getPublishedYear() {
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear) {
        this.publishedYear = publishedYear;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        this.availableCopies = availableCopies;
    }

    @Override
    public String toString() {
        return String.format("Book[id=%d, title='%s', author='%s', year=%d, copies=%d]",
                             bookId, title, author, publishedYear, availableCopies);
    }

}
