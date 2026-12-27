package hust.soict.computerscience.aims;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;
import java.util.Scanner;
import javax.swing.JOptionPane;

public class Aims {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Store store = new Store();
    private static final Cart cart = new Cart();

    public static void main(String[] args) {
        seedStore();
        int choice;
        do {
            showMenu();
            choice = readChoice(0, 3);
            switch (choice) {
                case 1: viewStore(); break;
                case 2: updateStore(); break;
                case 3: seeCurrentCart(); break;
                case 0: System.out.println("Goodbye!"); break;
            }
        } while (choice != 0);
    }

    // ---------- Menus ----------
    public static void showMenu() {
        System.out.println("AIMS: ");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. See details of a media");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    // The "Play" line is shown only for playable media (CD and DVD)
    public static void mediaDetailsMenu(boolean playable) {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        if (playable) {
            System.out.println("2. Play");
        }
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println(playable ? "Please choose a number: 0-1-2" : "Please choose a number: 0-1");
    }

    public static void cartMenu() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    // ---------- View store ----------
    private static void viewStore() {
        boolean back = false;
        while (!back) {
            store.print();
            storeMenu();
            switch (readChoice(0, 4)) {
                case 1: seeMediaDetails(); break;
                case 2: addMediaToCartByTitle(); break;
                case 3: playMediaFromStore(); break;
                case 4: seeCurrentCart(); break;
                case 0: back = true; break;
            }
        }
    }

    private static void seeMediaDetails() {
        Media media = store.searchByTitle(readLine("Enter the title of the media: "));
        if (media == null) {
            System.out.println("No media with that title was found in the store.");
            return;
        }
        System.out.println(media);
        boolean playable = media instanceof Playable;
        mediaDetailsMenu(playable);
        int choice = readChoice(0, playable ? 2 : 1);
        if (choice == 1) {
            addToCart(media);
        } else if (choice == 2) {
            play(media);
        }
    }

    private static void addMediaToCartByTitle() {
        Media media = store.searchByTitle(readLine("Enter the title of the media to add to the cart: "));
        if (media == null) {
            System.out.println("No media with that title was found in the store.");
            return;
        }
        addToCart(media);
    }

    private static void playMediaFromStore() {
        Media media = store.searchByTitle(readLine("Enter the title of the media to play: "));
        if (media == null) {
            System.out.println("No media with that title was found in the store.");
            return;
        }
        play(media);
    }

    private static void addToCart(Media media) {
        boolean added;
        try {
            added = cart.addMedia(media);
        } catch (LimitExceededException e) {
            System.out.println(e.getMessage());
            return;
        }
        if (added && media instanceof DigitalVideoDisc) {
            System.out.println("Number of DVDs in the cart: " + cart.countDVDs());
        }
    }

    private static void play(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException e) {
                System.err.println("getMessage(): " + e.getMessage());
                System.err.println("toString():   " + e);
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, e.getMessage(), "Illegal media length", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            System.out.println("\"" + media.getTitle() + "\" cannot be played.");
        }
    }

    // ---------- Update store ----------
    private static void updateStore() {
        System.out.println("Options: ");
        System.out.println("--------------------------------");
        System.out.println("1. Add a media to the store");
        System.out.println("2. Remove a media from the store");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
        switch (readChoice(0, 2)) {
            case 1: addMediaToStore(); break;
            case 2: removeMediaFromStore(); break;
            case 0: break;
        }
    }

    private static void removeMediaFromStore() {
        Media media = store.searchByTitle(readLine("Enter the title of the media to remove: "));
        if (media == null) {
            System.out.println("No media with that title was found in the store.");
            return;
        }
        store.removeMedia(media);
    }

    private static void addMediaToStore() {
        try {
            readAndAddMedia();
        } catch (IllegalArgumentException e) {
            System.out.println("Cannot create the media: " + e.getMessage());
        }
    }

    private static void readAndAddMedia() {
        System.out.println("Type of media: 1. DVD  2. CD  3. Book  0. Cancel");
        int type = readChoice(0, 3);
        if (type == 0) {
            return;
        }
        String title = readLine("Title: ");
        String category = readLine("Category: ");

        if (type == 1) {
            String director = readLine("Director: ");
            int length = readInt("Length (minutes): ");
            float cost = readFloat("Cost: ");
            store.addMedia(new DigitalVideoDisc(title, category, director, length, cost));
        } else if (type == 2) {
            String artist = readLine("Artist: ");
            String director = readLine("Director: ");
            float cost = readFloat("Cost: ");
            CompactDisc cd = new CompactDisc(title, category, artist, director, cost);
            while (readLine("Add a track? (y/n): ").equalsIgnoreCase("y")) {
                String trackTitle = readLine("Track title: ");
                int trackLength = readInt("Track length (seconds): ");
                cd.addTrack(new Track(trackTitle, trackLength));
            }
            store.addMedia(cd);
        } else {
            float cost = readFloat("Cost: ");
            String content = readLine("Content (text, used to count tokens): ");
            Book book = new Book(title, category, cost, content);
            while (readLine("Add an author? (y/n): ").equalsIgnoreCase("y")) {
                book.addAuthor(readLine("Author name: "));
            }
            store.addMedia(book);
        }
    }

    // ---------- Current cart ----------
    private static void seeCurrentCart() {
        boolean back = false;
        while (!back) {
            cart.print();
            cartMenu();
            switch (readChoice(0, 5)) {
                case 1: filterCart(); break;
                case 2: sortCart(); break;
                case 3: removeFromCart(); break;
                case 4: playFromCart(); break;
                case 5: back = placeOrder(); break;
                case 0: back = true; break;
            }
        }
    }

    private static void filterCart() {
        System.out.println("Filter by: 1. ID  2. Title  0. Back");
        switch (readChoice(0, 2)) {
            case 1: cart.searchById(readInt("Enter the ID: ")); break;
            case 2: cart.searchByTitle(readLine("Enter keyword(s) of the title: ")); break;
            case 0: break;
        }
    }

    private static void sortCart() {
        System.out.println("Sort by: 1. Title  2. Cost  0. Back");
        switch (readChoice(0, 2)) {
            case 1: cart.sortByTitle(); break;   // the list is printed again when the menu loops
            case 2: cart.sortByCost(); break;
            case 0: break;
        }
    }

    private static void removeFromCart() {
        Media media = cart.findByTitle(readLine("Enter the title of the media to remove: "));
        if (media == null) {
            System.out.println("No media with that title was found in the cart.");
            return;
        }
        cart.removeMedia(media);
    }

    private static void playFromCart() {
        Media media = cart.findByTitle(readLine("Enter the title of the media to play: "));
        if (media == null) {
            System.out.println("No media with that title was found in the cart.");
            return;
        }
        play(media);
    }

    // Returns true if an order was placed
    private static boolean placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("The cart is empty, so there is nothing to order.");
            return false;
        }
        System.out.println("An order is created. Thank you!");
        cart.clear();
        return true;
    }

    // ---------- Input helpers ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readChoice(int min, int max) {
        while (true) {
            try {
                int n = Integer.parseInt(scanner.nextLine().trim());
                if (min <= n && n <= max) {
                    return n;
                }
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Invalid choice. Please enter a number from " + min + " to " + max + ":");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static float readFloat(String prompt) {
        while (true) {
            try {
                return Float.parseFloat(readLine(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, for example 19.95.");
            }
        }
    }

    // ---------- Sample data so the menus have something to show ----------
    private static void seedStore() {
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
            87, 
            24.95f)
        );
        store.addMedia(new DigitalVideoDisc(
            "Aladin", 
            "Animation",
            "Ron Clements", 
            90, 
            18.99f)
        );

        CompactDisc cd = new CompactDisc(
            "Greatest Hits", 
            "Pop", 
            "Some Artist",
            "Some Director", 
            15.5f
        );
        cd.addTrack(new Track("Song A", 200));
        cd.addTrack(new Track("Song B", 180));
        store.addMedia(cd);

        Book book = new Book(
            "Clean Code", 
            "Programming", 
            35.5f, 
            "one two three four"
        );
        book.addAuthor("Robert C. Martin");
        store.addMedia(book);
    }
}