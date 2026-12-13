package hust.soict.computerscience.test.store;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        Book book = new Book("Clean Code", "Programming", 35.5f, "one two three four");
        CompactDisc cd = new CompactDisc("Greatest Hits", "Pop", "Some Artist", "Some Director", 15.5f);
        cd.addTrack(new Track("Song A", 200));

        System.out.println("--- Add media ---");
        store.addMedia(dvd1);
        store.addMedia(dvd2);
        store.addMedia(book);
        store.addMedia(cd);
        store.print();

        System.out.println("\n--- Remove one in the middle ---");
        store.removeMedia(dvd2);
        store.print();

        System.out.println("\n--- Remove an item that is not in the store ---");
        store.removeMedia(dvd2);

        System.out.println("\n--- Add null ---");
        store.addMedia(null);

        System.out.println("\n--- Search by title ---");
        System.out.println(store.searchByTitle("clean code"));
        System.out.println(store.searchByTitle("matrix"));   // null
    }
}