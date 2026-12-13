package com.library.ui;

import com.library.service.Library;
import com.library.model.LibraryItem;
import com.library.model.Book;
import com.library.model.Magazine;
import com.library.model.Borrowable;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class MainFrame extends JFrame {
    private Library library;

    // Form Components
    private JComboBox<String> typeComboBox;
    private JTextField titleField;
    private JTextField authorField;
    private JTextField yearField;
    private JComboBox<String> genreComboBox;
    private JTextField issueField;
    private JTextField searchField;

    // Table Components
    private JTable table;
    private DefaultTableModel model;

    // Action Buttons
    private JButton addButton;
    private JButton editButton;
    private JButton removeButton;
    private JButton borrowButton;
    private JButton returnButton;
    private JButton searchButton;
    private JButton clearButton;
    private JButton resetSearchButton;

    public MainFrame(){
        library = new Library();

        setTitle("Personal Library Manager");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Top panel with the input form and search bar
        JPanel northPanel = new JPanel();
        northPanel.setLayout(new BorderLayout());

        // Search panel
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(6, 2));
        formPanel.setBorder(BorderFactory.createTitledBorder("Item Information"));

        typeComboBox = new JComboBox<String>();
        typeComboBox.addItem("Book");
        typeComboBox.addItem("Magazine");

        titleField = new JTextField();
        authorField = new JTextField();
        yearField = new JTextField();

        genreComboBox = new JComboBox<String>();
        genreComboBox.addItem("Romance");
        genreComboBox.addItem("Tragedy");
        genreComboBox.addItem("Fantasy");
        genreComboBox.addItem("Mystery");
        genreComboBox.addItem("Horror");
        genreComboBox.addItem("History");
        genreComboBox.addItem("Comedy");

        issueField = new JTextField();

        formPanel.add(new JLabel("Item Type:"));
        formPanel.add(typeComboBox);
        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);
        formPanel.add(new JLabel("Author:"));
        formPanel.add(authorField);
        formPanel.add(new JLabel("Year:"));
        formPanel.add(yearField);
        formPanel.add(new JLabel("Genre:"));
        formPanel.add(genreComboBox);
        formPanel.add(new JLabel("Issue Number:"));
        formPanel.add(issueField);

        northPanel.add(formPanel, BorderLayout.CENTER);

        JPanel searchPanel = new JPanel();
        searchPanel.setLayout(new FlowLayout(FlowLayout.LEFT));

        searchPanel.add(new JLabel("Search Title/Author/ID:"));
        searchField = new JTextField(20);
        searchButton = new JButton("Search");
        resetSearchButton = new JButton("Show All");

        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(resetSearchButton);

        northPanel.add(searchPanel, BorderLayout.SOUTH);
        add(northPanel, BorderLayout.NORTH);

        // Fields available depending on whether the item is a Book or a Magazine
        typeComboBox.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                updateFormFields();
            }
        });

        updateFormFields();

        //Center panel
        String[] columns = {
                "ID",
                "Type",
                "Title",
                "Author",
                "Year",
                "Genre",
                "Issue Number",
                "Status"
        };

        model = new DefaultTableModel(columns, 0){
            @Override
            public boolean isCellEditable(int row, int column){
                return false;
            }
        };
        table = new JTable(model);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // Bottom panel action buttons
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        addButton = new JButton("Add");
        editButton = new JButton("Edit");
        removeButton = new JButton("Delete");
        borrowButton = new JButton("Borrow");
        returnButton = new JButton("Return");
        clearButton = new JButton("Clear");

        buttonPanel.add(addButton);
        buttonPanel.add(editButton);
        buttonPanel.add(removeButton);
        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // Button event listeners
        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addItem();
            }
        });

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                editItem();
            }
        });

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                deleteItem();
            }
        });

        borrowButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                borrowItem();
            }
        });

        returnButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                returnItem();
            }
        });

        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchTable();
            }
        });

        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });

        resetSearchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                searchField.setText("");
                refreshTable();
            }
        });

        // Single click loads the row info into the form
        // Double click opens the item details
        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                loadSelectedItem();
                if(e.getClickCount() == 2){
                    showDetails();
                }
            }
        });
        refreshTable();
    }

    // Enables the fields based on the selected type
    private void updateFormFields(){
        String selected = (String) typeComboBox.getSelectedItem();

        if(selected.equals("Book")){
            authorField.setEnabled(true);
            genreComboBox.setEnabled(true);
            issueField.setEnabled(false);
        }else{
            authorField.setEnabled(false);
            genreComboBox.setEnabled(false);
            issueField.setEnabled(true);
        }
    }

    // Validate the inputs and adds the item to the library
    private void addItem(){
        String type = (String) typeComboBox.getSelectedItem();
        String title = titleField.getText().trim();
        String yearText = yearField.getText().trim();

        if(title.equals("")){
            JOptionPane.showMessageDialog(this, "No title input");
            return;
        }
        if(yearText.equals("")){
            JOptionPane.showMessageDialog(this, "No year input");
            return;
        }
        int year = 0;
        try{
            year = Integer.parseInt(yearText);
        } catch (Exception e){
            JOptionPane.showMessageDialog(this, "Year should be a number");
            return;
        }

        try{
            if(type.equals("Book")) {
                String author = authorField.getText().trim();
                String genre = (String) genreComboBox.getSelectedItem();
                Book book = new Book(0, title, year, author, genre);
                library.add(book);
            }else{
                String issueText = issueField.getText().trim();
                if(issueText.equals("")){
                    JOptionPane.showMessageDialog(this, "No Issue Number input");
                    return;
                }
                int issueNumber = Integer.parseInt(issueText);
                Magazine mag = new Magazine(0, title, year, issueNumber);
                library.add(mag);
            }

            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Item Added!");
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Issue Number should be a number");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    //Update the selected item only if it is not currently being borrowed
    private void editItem(){
        int id = getSelectedId();
        if(id == -1){
            JOptionPane.showMessageDialog(this, "Please select an item from the table");
            return;
        }
        LibraryItem oldItem = library.findItemById(id);

        if(oldItem instanceof Borrowable){
            Borrowable b = (Borrowable) oldItem;
            if(b.isBorrowed() == true){
                JOptionPane.showMessageDialog(this, "Return the item before editing");
                return;
            }
        }

        String type = (String) typeComboBox.getSelectedItem();
        String title = titleField.getText().trim();
        String yearText = yearField.getText().trim();

        if(title.equals("") || yearText.equals("")){
            JOptionPane.showMessageDialog(this, "No Title input");
            return;
        }

        int year = 0;
        try{
            year = Integer.parseInt(yearText);
        }catch (Exception e){
            JOptionPane.showMessageDialog(this, "Year should be a number");
            return;
        }

        try{
            if(type.equals("Book")) {
                String author = authorField.getText().trim();
                String genre = (String) genreComboBox.getSelectedItem();
                Book updatedBook = new Book(0, title, year, author, genre);
                library.update(id, updatedBook);
            }else{
                String issueText = issueField.getText().trim();
                if(issueText.equals("")){
                    JOptionPane.showMessageDialog(this, "No issueText input");
                    return;
                }
                int issueNumber = Integer.parseInt(issueText);
                Magazine updatedMag = new Magazine(0, title, year, issueNumber);
                library.update(id, updatedMag);
            }

            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Item Updated!");
        } catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this, "Issue number should be a number");
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    // Delete the selected item
    private void deleteItem() {
        int id = getSelectedId();

        if (id == -1) {
            JOptionPane.showMessageDialog(this, "Please select an item from the table");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to delete this?", "Confirm", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            library.remove(id);
            refreshTable();
            clearForm();
            JOptionPane.showMessageDialog(this, "Item deleted!");
        }
    }

    // Asks for the borrower's name and changes the status to borrowed
    private void borrowItem(){
        int id = getSelectedId();

        if(id == -1){
            JOptionPane.showMessageDialog(this, "Please select an item from the table");
            return;
        }
        LibraryItem item = library.findItemById(id);

        if(item instanceof Borrowable){
            Borrowable borrowable = (Borrowable) item;

            if(borrowable.isBorrowed() == true){
                JOptionPane.showMessageDialog(this, "This item is already borrowed");
                return;
            }

            String name = JOptionPane.showInputDialog(this, "Enter borrower's name:");
            if(name == null || name.trim().equals("")){
                JOptionPane.showMessageDialog(this, "No Name input");
                return;
            }

            try {
                borrowable.borrow(name);
                refreshTable();
                JOptionPane.showMessageDialog(this, "Item borrowed by " + name);
            }catch (IllegalArgumentException e){
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }else {
            JOptionPane.showMessageDialog(this, "This item cannot be borrowed.");
        }
    }

    // Returns the borrowed item and changes the status to Available
    private void returnItem(){
        int id = getSelectedId();

        if(id == -1){
            JOptionPane.showMessageDialog(this, "Please select an item from the table");
            return;
        }

        LibraryItem item = library.findItemById(id);

        if(item instanceof Borrowable){
            Borrowable borrowable = (Borrowable) item;

            if(borrowable.isBorrowed() == false){
                JOptionPane.showMessageDialog(this, "This item is available");
                return;
            }

            try {
                borrowable.returnItem();
                refreshTable();
                JOptionPane.showMessageDialog(this, "Item returned!");
            }catch (IllegalArgumentException e){
                JOptionPane.showMessageDialog(this, e.getMessage());
            }
        }
    }

    // Brings back all the items from the Library into the table
    private void refreshTable(){
        model.setRowCount(0);
        ArrayList<LibraryItem> items = library.getAll();

        for (int i = 0; i < items.size(); i++){
            LibraryItem item = items.get(i);
            addRowToTable(item);
        }
    }

    // Adds one LibraryItem to the row of the table
    private void addRowToTable(LibraryItem item){
        String type = "";
        String author = "N/A";
        String genre = "N/A";
        String issueNumber = "N/A";
        String status = "Available";

        if(item instanceof Book){
            Book book = (Book) item;
            type = "Book";
            author = book.getAuthor();
            genre = book.getGenre();

            if (book.isBorrowed() == true){
                status = "Borrowed (" + book.getName() + ")";
            }else{
                status = "Available";
            }
        }else if(item instanceof Magazine){
            Magazine magazine = (Magazine) item;
            type = "Magazine";
            issueNumber = "" + magazine.getIssueNumber();

            if(magazine.isBorrowed() == true){
                status = "Borrowed";
            }else{
                status = "Available";
            }
        }

        Object[] row = new Object[8];
        row[0] = item.getId();
        row[1] = type;
        row[2] = item.getTitle();
        row[3] = author;
        row[4] = item.getYear();
        row[5] = genre;
        row[6] = issueNumber;
        row[7] = status;
        model.addRow(row);
    }

    private int getSelectedId(){
        int selectRow = table.getSelectedRow();
        if(selectRow == -1){
            return -1;
        }
        String idString = model.getValueAt(selectRow, 0).toString();
        return Integer.parseInt(idString);
    }

    // Fills the form with data from the selected item
    private void loadSelectedItem(){
        int id = getSelectedId();

        if(id == -1){
            return;
        }

        LibraryItem item = library.findItemById(id);

        if(item != null){
            titleField.setText(item.getTitle());
            yearField.setText("" + item.getYear());

            if(item instanceof Book){
                Book book = (Book) item;
                typeComboBox.setSelectedItem("Book");
                authorField.setText(book.getAuthor());
                genreComboBox.setSelectedItem(book.getGenre());
                issueField.setText("");
            }else if(item instanceof Magazine){
                Magazine magazine = (Magazine) item;
                typeComboBox.setSelectedItem("Magazine");
                authorField.setText("");
                issueField.setText("" + magazine.getIssueNumber());
            }
            updateFormFields();
        }
    }

    // Clears the form fields and the selected item in the table
    private void clearForm(){
        titleField.setText("");
        authorField.setText("");
        yearField.setText("");
        issueField.setText("");

        typeComboBox.setSelectedIndex(0);
        genreComboBox.setSelectedIndex(0);

        table.clearSelection();
        updateFormFields();
    }

    // Shows the matched items based on the search word in the table
    private void searchTable(){
        String keyword = searchField.getText().trim();

        if(keyword.equals("")){
            refreshTable();
            return;
        }

        model.setRowCount(0);
        ArrayList<LibraryItem> results = library.search(keyword);

        for(int i = 0; i < results.size(); i++){
            addRowToTable(results.get(i));
        }
    }

    // Shows a popup with details of the double-clicked item
    private void showDetails(){
        int id = getSelectedId();

        if(id == -1){
            return;
        }

        LibraryItem item= library.findItemById(id);

        if(item != null){
            JOptionPane.showMessageDialog(
                    this,
                    item.getDetails(),
                    "Item Details",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }
}
