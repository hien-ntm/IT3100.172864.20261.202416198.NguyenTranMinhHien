package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.store.Store;
import javax.swing.*;

public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfDirector, tfLength;

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store, "Add DVD");
        tfDirector = addField("Director:");
        tfLength = addField("Length:");
        showScreen();
    }

    @Override
    protected Media createMedia() {
        return new DigitalVideoDisc(
            getMediaTitle(), 
            getMediaCategory(),
            tfDirector.getText().trim(),
            Integer.parseInt(tfLength.getText().trim()), 
            getMediaCost()
        );
    }
}