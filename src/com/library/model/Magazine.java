package com.library.model;

public class Magazine extends LibraryItem implements Borrowable{
    private int issueNumber;
    private boolean borrowed = false;

    public Magazine(int id, String name, int year, int issueNumber){
        super(id, name, year);
        this.issueNumber = issueNumber;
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
    public String toString() {
        return super.toString() +
                "issueNumber=" + issueNumber +
                '}';
    }

    @Override
    public String getDetails(){
        return ("Magazine: " + getTitle() +
                "\nPublished on " + getYear() +
                "\nIssue Number: " + getIssueNumber());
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
}
