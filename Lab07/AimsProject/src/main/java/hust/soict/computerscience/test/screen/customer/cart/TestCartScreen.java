package hust.soict.computerscience.test.screen.customer.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.screen.customer.controller.CartController;
import hust.soict.computerscience.aims.store.Store;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestCartScreen extends Application {
    private static Store store;
    private static Cart cart;

    @Override
    public void start(Stage primaryStage) throws Exception {
        final String CART_FXML_FILE_PATH = "/hust/soict/computerscience/aims/screen/customer/view/Cart.fxml";
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(CART_FXML_FILE_PATH));
        fxmlLoader.setController(new CartController(store, cart));
        Parent root = fxmlLoader.load();

        primaryStage.setTitle("Cart");
        primaryStage.setScene(new Scene(root));
        primaryStage.show();
    }

    public static void main(String[] args) throws LimitExceededException {
        store = new Store();
        cart = new Cart();

        cart.addMedia(new DigitalVideoDisc("The Lion King", "Animation", "Roger Allers", 87, 19.95f));
        cart.addMedia(new DigitalVideoDisc("Star Wars", "Science Fiction", "George Lucas", 124, 24.95f));

        CompactDisc abbeyRoad = new CompactDisc("Abbey Road", "Rock", "The Beatles", "George Martin", 15.50f);
        abbeyRoad.addTrack(new Track("Come Together", 259));
        abbeyRoad.addTrack(new Track("Something", 182));
        cart.addMedia(abbeyRoad);

        cart.addMedia(new Book("Clean Code", "Programming", 30.00f));

        launch(args);
    }
}