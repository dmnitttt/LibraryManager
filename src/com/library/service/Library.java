package com.library.service;
import com.library.model.LibraryItem;
import com.library.model.Book;
import java.util.ArrayList;

public class Library {
    private ArrayList<LibraryItem> items;
    private int size;
    private int id;

    public Library(){
        items = new ArrayList<>();
        this.size = 0;
        this.id = 1;
    }

    public void add(LibraryItem item){
        if (item == null){
            System.out.println("Invalid input");
            return;
        }
        item.setId(id++);
        id++;
        items.add(item);
        size++;
    }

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

    public LibraryItem findItembyId(int id){
        for(int i = 0; i < size; i++){
            LibraryItem current = items.get(i);
            if(current.getId() == id){
                return current;
            }
        }
        return null;
    }

    public ArrayList<LibraryItem> getAll(){
        ArrayList<LibraryItem> copy = new ArrayList<LibraryItem>();
        for(int i = 0; i < size; i++){
            copy.add(items.get(i));
        }
        return copy;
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

            if(isFound == true){
                match.add(item);
            }
        }
        return match;
    }
}
