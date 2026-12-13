package hust.soict.computerscience.aims.store;
import hust.soict.computerscience.aims.media.Media;
import java.util.ArrayList;

public class Store {
    private ArrayList<Media> itemsInStore = new ArrayList<Media>();

    public boolean addMedia(Media media) {
        if (media == null) {
            System.out.println("Cannot add a null item to the store.");
            return false;
        }
        if (itemsInStore.contains(media)) {
            System.out.println("\"" + media.getTitle() + "\" is already in the store.");
            return false;
        }
        itemsInStore.add(media);
        System.out.println("\"" + media.getTitle() + "\" has been added to the store.");
        return true;
    }

    public boolean removeMedia(Media media) {
        if (itemsInStore.remove(media)) {
            System.out.println("\"" + media.getTitle() + "\" has been removed from the store.");
            return true;
        }
        System.out.println("The item was not found in the store.");
        return false;
    }

    // Used later by the Aims menu (Task 18): find an item by exact title, ignoring case
    public Media searchByTitle(String title) {
        for (Media media : itemsInStore) {
            if (media.getTitle() != null && media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public void print() {
        System.out.println("***********************STORE***********************");
        for (int i = 0; i < itemsInStore.size(); i++) {
            System.out.println((i + 1) + ". " + itemsInStore.get(i));
        }
        System.out.println("Items in store: " + itemsInStore.size());
        System.out.println("***************************************************");
    }
}