package com.example.mp_s27030.Controllers;

import com.example.mp_s27030.HelloApplication;
import com.example.mp_s27030.Model.Order;
import com.example.mp_s27030.Model.OrderLine;
import com.example.mp_s27030.Model.OrderStatus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.Comparator;
import java.util.stream.Collectors;

/**
 * Controller for the Order Details View.
 * This class handles the display and interaction with order details,
 * including showing order information, items, and allowing navigation to finalization.
 */
public class OrderDetailsController {
    public ListView<OrderLine> ItemList;
    public TextField totalPriceField;
    private Order order;
    public Label OrderIDLabel;
    public Label StatusLabel;
    public Label NameLabel;
    public Label EmailLabel;
    public Label PhoneLabel;
    public Label AddersLabel;
    public TextArea DescriptionTextArea;
    public Button BackButton;
    public Button NextButton;
    public Label CreatedAtLabel;

    /**
     * Initializes the Order Details View.
     * This method is called when the view is loaded and sets up the initial state of the text areas and fields.
     */
    public void initialize() {
        DescriptionTextArea.setEditable(false);
        totalPriceField.setEditable(false);
    }

    /**
     * Sets the order for this view and loads the associated data.
     *
     * @param order the order to set
     */
    public void setOrder(Order order) {
        this.order = order;
        loadData();
    }

    /**
     * Loads the order data into the view components.
     * This method populates labels, text areas, and lists with the order's details.
     */
    private void loadData() {
        if (order != null) {
            OrderIDLabel.setText("Order ID : " + order.getOrderID());
            StatusLabel.setText("Status : " + order.getStatus().toString());
            NameLabel.setText("Client : " + order.getClient().getName() + " " + order.getClient().getSurname());
            EmailLabel.setText("Email : " + order.getClient().getEmail());
            PhoneLabel.setText("Phone : " + order.getClient().getPhoneNumber());
            AddersLabel.setText("Address : " + order.getClient().getAddress().toString());
            DescriptionTextArea.setText(order.getDescription());
            CreatedAtLabel.setText("Date : " + order.getCreationDate().toLocalDate().toString());
            ObservableList<OrderLine> items = FXCollections.observableList(order.getOrderLines().stream().sorted(Comparator.comparingDouble(OrderLine::getCalculatedPrice).reversed()).collect(Collectors.toList()));
            ItemList.setItems(items);
            totalPriceField.setText(String.format("%.2f", order.getTotalPrice()));
        }
    }

    /**
     * Handles the action of going back to the previous view.
     * This method loads the Sound Technician Home View and sets the technician for it.
     *
     * @param event the action event triggered by the button click
     * @throws IOException if there is an error loading the FXML file
     */
    public void goBack(ActionEvent event) throws IOException {
        URL url = getClass().getResource("/com/example/mp_s27030/SoundTechnicianHomeView.fxml");
        System.out.println("FXML URL: " + url);
        FXMLLoader loader = new FXMLLoader(url);
        Parent root = loader.load();

        SoundTechnicianHomeView controller = loader.getController();
        controller.setTechnician(order.getSoundTechnician());

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.getScene().setRoot(root);
    }

    /**
     * Handles the action of rendering the order finalization window.
     * This method checks if the order is already completed and, if not, loads the Order Finalization View.
     *
     * @param event the action event triggered by the button click
     */
    public void renderOrderFinalizationWindow(ActionEvent event) {
        if (order.getStatus() == OrderStatus.COMPLETED) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Order Finalization");
            alert.setHeaderText(null);
            alert.setContentText("This order is already completed.");
            alert.showAndWait();
            return;
        }
        try {
            URL url = HelloApplication.class.getResource("/com/example/mp_s27030/OrderFinnalizationView.fxml");
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();

            OrderFinalizationView controller = loader.getController();
            controller.setOrder(order);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setWidth(1215);
            stage.getScene().setRoot(root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
