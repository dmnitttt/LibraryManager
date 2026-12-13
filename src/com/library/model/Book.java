package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;

    public Book(int id, String title, int year, String author, String genre){
        super(id, title, year);
        this.author = author;
        this.genre = genre;
        borrowed = false;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if(author == null || author.isEmpty()){
            System.out.println(("Invalid input"));
            return;
        }
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.isEmpty()){
            System.out.println(("Invalid input"));
            return;
        }
        this.genre = genre;
    }

    @Override
    public void borrow(String name){
        if(name == null){
            System.out.println("Invalid input");
            return;
        }
        if(isBorrowed()){
            System.out.println("This book is not available.");
            return;
        }
        borrowed = true;
        System.out.println(getTitle() + " is borrowed successfully!");
    }

    @Override
    public void returnItem(){
        if(!isBorrowed()){
            System.out.println("This book was not borrowed");
            return;
        }
        borrowed = false;
        System.out.println(getTitle() + " is successfully returned!");
    }

    @Override
    public boolean isBorrowed(){
        return borrowed;
    }

    @Override
    public String toString() {
        return getTitle() + " by " + author;
    }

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
