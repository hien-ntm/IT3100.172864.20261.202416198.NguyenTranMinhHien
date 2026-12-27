package hust.soict.computerscience.aims.screen.customer.controller;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.exception.PlayerException;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.store.Store;
import javafx.collections.ListChangeListener;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import java.io.IOException;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CartController {
    private Store store;
    private Cart cart;
    private FilteredList<Media> filteredMedia;

    @FXML
    private TableView<Media> tblMedia;
    @FXML
    private TableColumn<Media, Integer> colMediaId;
    @FXML
    private TableColumn<Media, String> colMediaTitle;
    @FXML
    private TableColumn<Media, String> colMediaCategory;
    @FXML
    private TableColumn<Media, Float> colMediaCost;
    @FXML
    private Button btnPlay;
    @FXML
    private Button btnRemove;
    @FXML
    private Label costLabel;
    @FXML
    private TextField tfFilter;
    @FXML
    private RadioButton radioBtnFilterId;
    @FXML
    private RadioButton radioBtnFilterTitle;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    public void initialize() {
        // Each column reads the property through the matching getter (getId(), getTitle(), ...)
        colMediaId.setCellValueFactory(new PropertyValueFactory<Media, Integer>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<Media, String>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<Media, String>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<Media, Float>("cost"));
        filteredMedia = new FilteredList<>(cart.getItemsOrdered(), media -> true);
        tblMedia.setItems(filteredMedia);
        tblMedia.setPlaceholder(new Label("No items to show"));

        // Re-apply the filter whenever the text or the criterion changes
        tfFilter.textProperty().addListener(
                (observable, oldValue, newValue) -> showFilteredMedia(newValue));
        radioBtnFilterId.selectedProperty().addListener(
                (observable, oldValue, newValue) -> showFilteredMedia(tfFilter.getText()));
        tblMedia.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        // The buttons only appear when a row is selected
        btnPlay.setVisible(false);
        btnRemove.setVisible(false);
        tblMedia.getSelectionModel()
                .selectedItemProperty()
                .addListener((observable, oldValue, newValue) -> updateButtonBar(newValue));

        // Keep the total in step with the cart
        updateTotalCost();
        cart.getItemsOrdered().addListener((ListChangeListener<Media>) change -> updateTotalCost());
    }

    void showFilteredMedia(String text) {
        String filter = (text == null) ? "" : text.trim();
        if (filter.isEmpty()) {
            filteredMedia.setPredicate(media -> true);
        } else if (radioBtnFilterId.isSelected()) {
            filteredMedia.setPredicate(media -> String.valueOf(media.getId()).equals(filter));
        } else {
            filteredMedia.setPredicate(media -> media.isMatch(filter));
        }
    }

    void updateButtonBar(Media media) {
        if (media == null) {
            btnPlay.setVisible(false);
            btnRemove.setVisible(false);
        } else {
            btnRemove.setVisible(true);
            btnPlay.setVisible(media instanceof Playable);
        }
    }

    private void updateTotalCost() {
        costLabel.setText(String.format("%.2f $", cart.totalCost()));
    }

    @FXML
    void btnRemovePressed(ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) {
            cart.removeMedia(media);
        }
    }

    @FXML
    void btnPlayPressed(ActionEvent event) {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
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

    @FXML
    void btnViewStorePressed(ActionEvent event) {
        try {
            final String STORE_FXML_FILE_PATH =
                    "/hust/soict/computerscience/aims/screen/customer/view/Store.fxml";
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(STORE_FXML_FILE_PATH));
            fxmlLoader.setController(new ViewStoreController(store, cart));
            Parent root = fxmlLoader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Store");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void btnPlaceOrderPressed(ActionEvent event) {
        if (cart.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Place order");
            alert.setHeaderText(null);
            alert.setContentText("Your cart is empty.");
            alert.showAndWait();
            return;
        }

        int count = cart.getItemsOrdered().size();
        float total = cart.totalCost();
        cart.clear();

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Place order");
        alert.setHeaderText("Order created");
        alert.setContentText(String.format("Your order of %d item(s), total %.2f $, has been created. The cart is now empty.", count, total));
        alert.showAndWait();
    }
}