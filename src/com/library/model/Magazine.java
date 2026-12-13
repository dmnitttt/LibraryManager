package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;
    private String name;

    // // Magazine constructor. Calls the setters so that it is validated immediately
    public Magazine(int id, String name, int year, int issueNumber){
        super(id, name, year);
        setIssueNumber(issueNumber);
        borrowed = false;
    }

    // Returns the magazine's issue number
    public int getIssueNumber() {
        return issueNumber;
    }

    // Validates that the issue number is greater than 0
    public void setIssueNumber(int issueNumber) {
        if(issueNumber <= 0){
            throw new IllegalArgumentException("No Issue Number input");
        }
        this.issueNumber = issueNumber;
    }

    // Marks the item as borrowed and store's the borrower's name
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

    // Prints a success message and clears the borrower's name
    @Override
    public void returnItem(){
        if(!isBorrowed()){
            throw new IllegalArgumentException("This magazine was not borrowed");
        }
        borrowed = false;
        this.name = "";
        System.out.println(getTitle() + " is successfully returned!");
    }

    // Returns true if the magazine is borrowed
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
        return getTitle() + "\nIssue No. " + issueNumber;
    }

    // Returns all magazine details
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
