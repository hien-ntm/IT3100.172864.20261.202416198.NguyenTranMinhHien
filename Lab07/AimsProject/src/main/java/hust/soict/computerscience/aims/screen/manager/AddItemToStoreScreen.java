package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;
import java.awt.*;
import javax.swing.*;

public abstract class AddItemToStoreScreen extends JFrame {
    protected Store store;
    private JPanel form = new JPanel(new GridBagLayout());
    private int row = 0;
    private JTextField tfTitle, tfCategory, tfCost;

    protected AddItemToStoreScreen(Store store, String screenTitle) {
        this.store = store;
        setTitle(screenTitle);
        tfTitle = addField("Title:");
        tfCategory = addField("Category:");
        tfCost = addField("Cost:");
    }

    protected JTextField addField(String label) {
        JTextField field = new JTextField(25);
        addRow(label, field);
        return field;
    }

    protected void addRow(String label, JComponent component) {
        GridBagConstraints c = new GridBagConstraints();
        c.gridy = row++;
        c.insets = new Insets(5, 5, 5, 5);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        form.add(new JLabel(label), c);

        c.gridx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(component, c);
    }

    protected void showScreen() {
        JButton btnAdd = new JButton("Add to store");
        btnAdd.addActionListener(e -> addToStore());
        JPanel bottom = new JPanel();
        bottom.add(btnAdd);

        setJMenuBar(StoreManagerScreen.createMenuBar(this, store));
        add(new JScrollPane(form), BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addToStore() {
        Media media;
        try {
            media = createMedia();
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Cannot add the item: " + e.getMessage(),
                    "Invalid input", JOptionPane.ERROR_MESSAGE);
            return;
        }
        String message = store.addMedia(media) ? "Added to the store." : "An item with this title is already in the store.";
        JOptionPane.showMessageDialog(this, message);
    }

    protected String getMediaTitle() { return tfTitle.getText().trim(); }
    protected String getMediaCategory() { return tfCategory.getText().trim(); }
    protected float getMediaCost() { return Float.parseFloat(tfCost.getText().trim()); }

    protected abstract Media createMedia();
}