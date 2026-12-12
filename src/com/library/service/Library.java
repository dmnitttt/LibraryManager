package com.library.service;
import com.library.model.LibraryItem;
import com.library.model.Book;
import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items;
    private int size;

    public Library(){
        items = new ArrayList<>();
        this.size = 0;
    }

    public void add(LibraryItem item){
        items.add(item);
        size++;
    }

    public void remove(int id){
        for(int i = 0; i < size; i++){
            if(items.get(i).getId() == id){
                items.remove(i);
                size--;
                break;

            }
        }
    }

    public void update(int id, LibraryItem item){
        for(int i = 0; i < size; i++){
            if(items.get(i).getId() == id){
                items.set(i, item);
                return;
            }
        }
    }

    public ArrayList<LibraryItem> getAll(){
        return new ArrayList<>(items);
    }

    public ArrayList<LibraryItem> search(String titleOrAuthor){
        ArrayList<LibraryItem> match = new ArrayList<>();

        for(LibraryItem item : items){
            boolean isFound = false;

            if(item.getTitle().equalsIgnoreCase(titleOrAuthor)){
                isFound = true;
            }

            if(item instanceof Book){
                Book book = (Book) item;
                if(book.getAuthor().equalsIgnoreCase(titleOrAuthor)){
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
