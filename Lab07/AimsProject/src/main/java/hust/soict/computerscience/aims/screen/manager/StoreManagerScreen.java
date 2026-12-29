package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.store.Store;
import java.awt.*;
import javax.swing.*;

public class StoreManagerScreen extends JFrame {
    private Store store;

    public StoreManagerScreen(Store store) {
        this.store = store;

        Container cp = getContentPane();
        cp.setLayout(new BorderLayout());
        cp.add(createNorth(), BorderLayout.NORTH);
        cp.add(new JScrollPane(createCenter()), BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Store");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar(this, store));
        north.add(createHeader());
        return north;
    }

    static JMenuBar createMenuBar(JFrame current, Store store) {
        JMenu menu = new JMenu("Options");

        JMenuItem viewStore = new JMenuItem("View store");
        viewStore.addActionListener(e -> {
            new StoreManagerScreen(store);
            current.dispose();
        });
        menu.add(viewStore);

        JMenu smUpdateStore = new JMenu("Update Store");

        JMenuItem addBook = new JMenuItem("Add Book");
        addBook.addActionListener(e -> {
            new AddBookToStoreScreen(store);
            current.dispose();
        });
        smUpdateStore.add(addBook);

        JMenuItem addCD = new JMenuItem("Add CD");
        addCD.addActionListener(e -> {
            new AddCompactDiscToStoreScreen(store);
            current.dispose();
        });
        smUpdateStore.add(addCD);

        JMenuItem addDVD = new JMenuItem("Add DVD");
        addDVD.addActionListener(e -> {
            new AddDigitalVideoDiscToStoreScreen(store);
            current.dispose();
        });
        smUpdateStore.add(addDVD);
        menu.add(smUpdateStore);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);
        return menuBar;
    }

    JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        header.add(Box.createRigidArea(new Dimension(10, 10)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(10, 10)));
        return header;
    }

    JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(0, 3, 2, 2));
        for (Media media : store.getItemsInStore()) {
            center.add(new MediaStore(media));
        }
        return center;
    }

    public static void main(String[] args) {
        Store store = new Store();
        store.addMedia(new DigitalVideoDisc(
            "The Lion King", 
            "Animation", 
            "Roger Allers", 
            87, 
            19.95f)
        );
        store.addMedia(new DigitalVideoDisc(
            "Star Wars", 
            "Science Fiction", 
            "George Lucas", 
            124, 
            24.95f)
        );

        CompactDisc cd = new CompactDisc(
            "Abbey Road", 
            "Rock", 
            "The Beatles", 
            "George Martin", 
            15.50f
        );
        cd.addTrack(new Track("Come Together", 259));
        cd.addTrack(new Track("Something", 182));
        store.addMedia(cd);

        store.addMedia(new Book("Clean Code", "Programming", 30.00f));

        new StoreManagerScreen(store);
    }
}