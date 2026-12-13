package com.library.service;
import com.library.model.LibraryItem;
import com.library.model.Book;
import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items;
    private int size;
    private int id;

    // Library Constructor
    public Library(){
        items = new ArrayList<LibraryItem>();
        this.size = 0;
        this.id = 1;
    }

    // Assigns a unique ID and adds a new item to the Library
    public void add(LibraryItem item){
        if (item == null){
            throw new IllegalArgumentException("No input");
        }
        item.setId(id++);
        items.add(item);
        size++;
    }

    // Finds an item by its ID and removes it from the list
    public void remove(int id){
        for(int i = 0; i < size; i++){
            LibraryItem current = items.get(i);
            if(current.getId() == id){
                items.remove(i);
                size--;
                break;

            }
        }
    }

    // Replaces the details of an item with new information while still having the same ID
    public void update(int id, LibraryItem item){
        for(int i = 0; i < size; i++){
            LibraryItem current = items.get(i);
            if(current.getId() == id){
                item.setId(id);
                items.set(i, item);
                return;
            }
        }
    }

    // Shows the item that matched the inputted ID
    public LibraryItem findItemById(int id){
        for(int i = 0; i < size; i++){
            LibraryItem current = items.get(i);
            if(current.getId() == id){
                return current;
            }
        }
        return null;
    }

    // Returns a copy of all items so that the main list is not edited directly
    public ArrayList<LibraryItem> getAll(){
        ArrayList<LibraryItem> copy = new ArrayList<LibraryItem>();
        for(int i = 0; i < size; i++){
            copy.add(items.get(i));
        }
        return copy;
    }

    // Search for items that matches the inputted title or author
    public ArrayList<LibraryItem> search(String input){
        ArrayList<LibraryItem> match = new ArrayList<>();

        for(LibraryItem item : items){
            boolean isFound = false;

            String id = "" + item.getId();
            if(id.equals(input)){
                isFound = true;
            }

            if(item.getTitle().equalsIgnoreCase(input)){
                isFound = true;
            }

            if(item instanceof Book){
                Book book = (Book) item;
                if(book.getAuthor().equalsIgnoreCase(input)){
                    isFound = true;
                }
            }

            if(isFound){
                match.add(item);
            }
        }
        return match;
    }
}
