package hust.soict.computerscience.test.cart;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        DigitalVideoDisc dvd2 = new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 87, 24.95f);
        DigitalVideoDisc dvd3 = new DigitalVideoDisc("Animation", "Aladin", 18.99f);
        Book book = new Book("Clean Code", "Programming", 35.5f, "one two three four");
        book.addAuthor("Robert C. Martin");
        CompactDisc cd = new CompactDisc("Greatest Hits", "Pop", "Some Artist", "Some Director", 15.5f);
        cd.addTrack(new Track("Song A", 200));

        cart.addMedia(dvd1);
        cart.addMedia(dvd2);
        cart.addMedia(dvd3);
        cart.addMedia(book);
        cart.addMedia(cd);
        cart.print();
        cart.searchByTitle("clean hits");   // matches the book and the CD

        System.out.println("\n--- Print cart ---");
        cart.print();

        System.out.println("\n--- Search by ID ---");
        cart.searchById(2);    // found
        cart.searchById(99);   // not found

        System.out.println("\n--- Search by title ---");
        cart.searchByTitle("lion");        // one match, case-insensitive
        cart.searchByTitle("STAR aladin"); // matches on either keyword
        cart.searchByTitle("matrix");      // no match
    }
}