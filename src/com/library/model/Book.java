package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String name;

    // Book constructor. Calls the setters so that it is validated immediately
    public Book(int id, String title, int year, String author, String genre){
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.name = "";
    }

    // Returns the author's name
    public String getAuthor() {
        return author;
    }

    // Validates that the author is not blank
    public void setAuthor(String author) {
        if(author == null || author.isEmpty()){
            throw new IllegalArgumentException("No Author input");
        }
        this.author = author;
    }

    // Returns the book's genre
    public String getGenre() {
        return genre;
    }

    // Validates that the genre is not blank
    public void setGenre(String genre) {
        if(genre == null || genre.isEmpty()){
            throw new IllegalArgumentException("No Genre input");
        }
        this.genre = genre;
    }

    // Marks the book as borrowed and stores the borrower's name
    @Override
    public void borrow(String name){
        if(name == null){
            throw new IllegalArgumentException("No Name input");
        }
        if(isBorrowed()){
            throw new IllegalArgumentException("No input");
        }
        this.borrowed = true;
        this.name = name;
        System.out.println(getTitle() + " is borrowed successfully!");
    }

    // Prints a success message and clears the borrower's name
    @Override
    public void returnItem(){
        if(!isBorrowed()){
            throw new IllegalArgumentException("This book was not borrowed");
        }
        borrowed = false;
        this.name = "";
        System.out.println(getTitle() + " is successfully returned!");
    }

    // Returns true if the book is borrowed
    @Override
    public boolean isBorrowed(){
        return borrowed;
    }

    // Returns the borrower's name
    public String getName(){
        return name;
    }

    @Override
    public String toString() {
        return getTitle() + " by " + author;
    }

    // Returns the book details
    @Override
    public String getDetails(){
        return "BOOK INFORMATION\n"
                + "ID: " + getId() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Author: " + author + "\n"
                + "Year: " + getYear() + "\n"
                + "Genre: " + genre + "\n"
                + "Status: " + (borrowed ? "Borrowed" : "Available");
    }
}
