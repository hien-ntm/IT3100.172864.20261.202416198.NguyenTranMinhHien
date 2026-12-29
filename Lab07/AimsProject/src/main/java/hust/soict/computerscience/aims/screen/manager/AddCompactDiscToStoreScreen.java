package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.store.Store;
import javax.swing.*;

public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private JTextField tfArtist, tfDirector;
    private JTextArea taTracks = new JTextArea(6, 25);

    public AddCompactDiscToStoreScreen(Store store) {
        super(store, "Add CD");
        tfArtist = addField("Artist:");
        tfDirector = addField("Director:");
        addRow("Tracks (title, length per line):", new JScrollPane(taTracks));
        showScreen();
    }

    @Override
    protected Media createMedia() {
        CompactDisc cd = new CompactDisc(
            getMediaTitle(), 
            getMediaCategory(),
            tfArtist.getText().trim(), 
            tfDirector.getText().trim(), 
            getMediaCost()
        );
        for (String line : taTracks.getText().split("\n")) {
            if (!line.isBlank()) {
                int comma = line.lastIndexOf(',');
                if (comma < 0) {
                    throw new IllegalArgumentException("Each track must be written as: title, length (line: " + line.trim() + ")");
                }
                cd.addTrack(new Track(
                    line.substring(0, comma).trim(),
                    Integer.parseInt(line.substring(comma + 1).trim())
                ));
            }
        }
        return cd;
    }
}