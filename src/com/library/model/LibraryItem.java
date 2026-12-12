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
        if(id <= 0){
            System.out.println("Invalid input");
            return;
        }
        this.id = id;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year <= 0 || year > 2026){
            System.out.println("Invalid year");
            return;
        }
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        if(title == null || title.isEmpty()){
            System.out.println(("Invalid input"));
            return;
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
