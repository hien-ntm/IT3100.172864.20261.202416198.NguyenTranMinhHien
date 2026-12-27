package hust.soict.computerscience.aims.screen.customer;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;
import hust.soict.computerscience.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class AimsCustomer extends Application {
    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String STORE_FXML_FILE_PATH =
                "/hust/soict/computerscience/aims/screen/customer/view/Store.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
        fxmlLoader.setController(new ViewStoreController(store, cart));
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Store");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) {
        store = new Store();
        cart = new Cart();
        store.addMedia(new DigitalVideoDisc("Corrupted Demo", "Demo", "Nobody", 0, 9.99f));

        store.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        store.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f));
        store.addMedia(new DigitalVideoDisc("Aladdin", "Animation", "Ron Clements", 90, 18.99f));

        CompactDisc abbeyRoad = new CompactDisc("Abbey Road", "Rock", "The Beatles", "George Martin", 15.50f);
        abbeyRoad.addTrack(new Track("Come Together", 259));
        abbeyRoad.addTrack(new Track("Something", 182));
        store.addMedia(abbeyRoad);

        CompactDisc thriller = new CompactDisc("Thriller", "Pop", "Michael Jackson", "Quincy Jones", 14.00f);
        thriller.addTrack(new Track("Beat It", 258));
        store.addMedia(thriller);

        store.addMedia(new Book("Clean Code", "Programming", 30.00f));
        store.addMedia(new Book("The Pragmatic Programmer", "Programming", 35.50f));

        launch(args);
    }
}