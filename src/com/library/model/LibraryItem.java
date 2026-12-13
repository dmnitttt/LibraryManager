package com.library.model;

public abstract class LibraryItem {
    private int id;
    private int year;
    private String title;

    public LibraryItem(int id, String title, int year){
        this.id = id;
        this.title = title;
        this.year = year;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year <= 1450 || year > 2026){
            throw new IllegalArgumentException("Year must be between 1450 and 2026.");
        }
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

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
