package hust.soict.computerscience.test.media;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;

public class EqualsTest {
    public static void main(String[] args) {
        DigitalVideoDisc a = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc b = new DigitalVideoDisc("Star Wars", "Other", "Someone", 10, 1f);
        System.out.println(a.equals(b));        // true: same title
        System.out.println(a.equals("Star Wars")); // false: not a Media, no exception
        System.out.println(a.equals(null));     // false

        Track t1 = new Track("Song A", 200);
        System.out.println(t1.equals(new Track("Song A", 200))); // true
        System.out.println(t1.equals(new Track("Song A", 180))); // false

        CompactDisc cd = new CompactDisc("Hits", "Pop", "Artist", "Dir", 10f);
        cd.addTrack(t1);
        cd.addTrack(new Track("Song A", 200));  // now rejected as a duplicate

        Cart cart = new Cart();
        cart.addMedia(a);
        cart.addMedia(b);                        // rejected: same title as a
    }
}