package hust.soict.computerscience.aims.cart;

import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Collections;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;
    private ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();

    public boolean addMedia(Media media) throws LimitExceededException {
        if (media == null) {
            System.out.println("Cannot add a null item to the cart.");
            return false;
        }
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            throw new LimitExceededException(
                "ERROR: The cart is full (limit: " + MAX_NUMBERS_ORDERED + " items), " + 
                "so \"" + media.getTitle() + "\" cannot be added."
            );
        }
        if (itemsOrdered.contains(media)) {
            System.out.println("\"" + media.getTitle() + "\" is already in the cart.");
            return false;
        }
        itemsOrdered.add(media);
        System.out.println("\"" + media.getTitle() + "\" has been added.");
        if (itemsOrdered.size() == MAX_NUMBERS_ORDERED - 1) {
            System.out.println("The cart is now almost full.");
        } else if (itemsOrdered.size() == MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is now full.");
        }
        return true;
    }

    public void addMedia(Media... mediaList) throws LimitExceededException {
        for (Media media : mediaList) {
            if (!addMedia(media)) return;
        }
    }

    public boolean removeMedia(Media media) {
        if (itemsOrdered.remove(media)) {
            System.out.println("\"" + media.getTitle() + "\" has been removed.");
            return true;
        }
        System.out.println("The item was not found in the cart.");
        return false;
    }

    public float totalCost() {
        float total = 0.0f;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void print() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        for (int i = 0; i < itemsOrdered.size(); i++) {
            System.out.println((i + 1) + ". " + itemsOrdered.get(i));
        }
        System.out.printf("Total cost: %.2f%n", totalCost());
        System.out.println("***************************************************");
    }

    public void searchById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                System.out.println("Found: " + media);
                return;
            }
        }
        System.out.println("No item found with ID " + id + " in the cart.");
    }

    public void searchByTitle(String keywords) {
        boolean found = false;
        for (Media media : itemsOrdered) {
            if (media.isMatch(keywords)) {
                if (!found) {
                    System.out.println("Search results for \"" + keywords + "\":");
                    found = true;
                }
                System.out.println("ID " + media.getId() + ": " + media);
            }
        }
        if (!found) {
            System.out.println("No item matching \"" + keywords + "\" found in the cart.");
        }
    }

    public void sortByTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    // Exact title lookup (ignoring case), used by the menus
    public Media findByTitle(String title) {
        for (Media media : itemsOrdered) {
            if (media.getTitle() != null && media.getTitle().equalsIgnoreCase(title)) {
                return media;
            }
        }
        return null;
    }

    public int countDVDs() {
        int count = 0;
        for (Media media : itemsOrdered) {
            if (media instanceof DigitalVideoDisc) {
                count++;
            }
        }
        return count;
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsOrdered;
    }

    public void clear() {
        itemsOrdered.clear();
    }

    public boolean isEmpty() {
        return itemsOrdered.isEmpty();
    }
}