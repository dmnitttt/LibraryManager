package com.library.model;

public abstract class LibraryItem {
    private int id;
    private int year;
    private String title;

    // LibraryItem constructor. Calls the setters so that it is validated immediately
    public LibraryItem(int id, String title, int year){
        this.id = id;
        setTitle(title);
        setYear(year);
    }

    // Returns the unique ID of the item
    public int getId() {
        return id;
    }

    // Sets the unique ID of the item
    public void setId(int id) {
        this.id = id;
    }

    // Returns the year published
    public int getYear() {
        return year;
    }

    // Validates that the year is between 1450 and the current year
    public void setYear(int year) {
        if(year <= 1450 || year > 2026){
            throw new IllegalArgumentException("Year must be between 1450 and 2026.");
        }
        this.year = year;
    }

    // Returns the item title
    public String getTitle() {
        return title;
    }

    // Validates that the title is not blank
    public void setTitle(String title) {
        if(title == null || title.isEmpty()){
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title;
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "id=" + id +
                ", year=" + year +
                ", title='" + title + '\'' +
                '}';
    }

    public abstract String getDetails();
}
