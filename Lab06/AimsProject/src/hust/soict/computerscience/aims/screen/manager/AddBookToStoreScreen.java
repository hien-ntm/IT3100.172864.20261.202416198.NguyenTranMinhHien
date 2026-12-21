package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.store.Store;
import javax.swing.*;

public class AddBookToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfAuthors;
    private JTextArea taContent = new JTextArea(6, 25);

    public AddBookToStoreScreen(Store store) {
        super(store, "Add Book");
        tfAuthors = addField("Authors (comma-separated):");
        addRow("Content:", new JScrollPane(taContent));
        showScreen();
    }

    @Override
    protected Media createMedia() {
        Book book = new Book(getMediaTitle(), getMediaCategory(),
                getMediaCost(), taContent.getText());
        for (String author : tfAuthors.getText().split(",")) {
            if (!author.isBlank()) {
                book.addAuthor(author.trim());
            }
        }
        return book;
    }
}