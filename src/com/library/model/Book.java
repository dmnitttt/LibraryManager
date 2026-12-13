package com.library.model;

public class Book extends LibraryItem implements Borrowable{
    private String author;
    private String genre;
    private boolean borrowed;
    private String name;

    public Book(int id, String title, int year, String author, String genre){
        super(id, title, year);
        setAuthor(author);
        setGenre(genre);
        this.borrowed = false;
        this.name = "";
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if(author == null || author.isEmpty()){
            throw new IllegalArgumentException("No Author input");
        }
        this.author = author;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        if(genre == null || genre.isEmpty()){
            throw new IllegalArgumentException("No Genre input");
        }
        this.genre = genre;
    }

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

    @Override
    public void returnItem(){
        if(!isBorrowed()){
            throw new IllegalArgumentException("This book was not borrowed");
        }
        borrowed = false;
        this.name = "";
        System.out.println(getTitle() + " is successfully returned!");
    }

    @Override
    public boolean isBorrowed(){
        return borrowed;
    }

    public String getName(){
        return name;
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
