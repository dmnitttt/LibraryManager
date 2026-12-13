package com.library.model;

//Interface for items that can be borrowed or returned
public interface Borrowable {
    void borrow(String name);
    void returnItem();
    boolean isBorrowed();
}
