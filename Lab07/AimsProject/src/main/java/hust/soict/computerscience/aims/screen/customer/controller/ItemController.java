package hust.soict.computerscience.aims.screen.customer.controller;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.LimitExceededException;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ItemController {
    private Media media;
    private Cart cart;

    @FXML
    private Button btnAddToCart;

    @FXML
    private Button btnPlay;

    @FXML
    private Label lblCost;

    @FXML
    private Label lblTitle;

    public ItemController(Cart cart) {
        this.cart = cart;
    }

    public void setData(Media media) {
        this.media = media;
        lblTitle.setText(media.getTitle());
        lblCost.setText(media.getCost() + " $");

        // Only DVDs and CDs can be played
        boolean playable = media instanceof Playable;
        btnPlay.setVisible(playable);
        btnPlay.setManaged(playable);
    }

    @FXML
    void btnAddToCartClicked(ActionEvent event) {
        boolean added;
        try {
            added = cart.addMedia(media);
        } catch (LimitExceededException e) {
            Alert full = new Alert(Alert.AlertType.ERROR);
            full.setTitle("Cart is full");
            full.setHeaderText(null);
            full.setContentText(e.getMessage());
            full.showAndWait();
            return;
        }
        Alert alert = new Alert(added ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING);
        alert.setTitle("Cart");
        alert.setHeaderText(null);
        alert.setContentText(added
                ? "\"" + media.getTitle() + "\" has been added to the cart."
                : "\"" + media.getTitle() + "\" could not be added (already in the cart, or the cart is full).");
        alert.showAndWait();
    }

    @FXML
    void btnPlayClicked(ActionEvent event) {
        if (media instanceof Playable playable) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Playing");
            alert.setHeaderText(media.getTitle());
            try {
                alert.setContentText(playable.getPlayInfo());
            } catch (PlayerException e) {
                alert.setAlertType(Alert.AlertType.ERROR);
                alert.setTitle("Cannot play");
                alert.setContentText(e.getMessage());
            }
            alert.showAndWait();
        }
    }
}