package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed;

    public Magazine(int id, String name, int year, int issueNumber){
        super(id, name, year);
        this.issueNumber = issueNumber;
        borrowed = false;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        if(issueNumber <= 0){
            System.out.println("Invalid input");
            return;
        }
        this.issueNumber = issueNumber;
    }

    @Override
    public void borrow(String name){
        if(name == null){
            System.out.println("Invalid input");
            return;
        }
        if(isBorrowed()){
            System.out.println("This magazine is not available.");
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
