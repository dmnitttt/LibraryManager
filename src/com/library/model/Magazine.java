package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;
    private String name;

    public Magazine(int id, String name, int year, int issueNumber){
        super(id, name, year);
        setIssueNumber(issueNumber);
        borrowed = false;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if(issueNumber <= 0){
            throw new IllegalArgumentException("No Issue Number input");
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrow(String name){
        if(name == null){
            throw new IllegalArgumentException("No Name input");
        }
        if(isBorrowed()){
            throw new IllegalArgumentException("No input");
        }
        borrowed = true;
        this.name = name;
        System.out.println(getTitle() + " is borrowed successfully!");
    }

    @Override
    public void returnItem(){
        if(!isBorrowed()){
            System.out.println("This book was not borrowed");
            return;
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
        return getTitle() + "\nIssue No. " + issueNumber;
    }

    @Override
    public String getDetails(){
        return "MAGAZINE INFORMATION\n"
                + "ID: " + getId() + "\n"
                + "Title: " + getTitle() + "\n"
                + "Year: " + getYear() + "\n"
                + "Issue Number: " + issueNumber + "\n"
                + "Status: " + (borrowed ? "Borrowed" : "Available");
    }
}
