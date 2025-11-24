package com.example.mp_s27030.Controllers;

import com.example.mp_s27030.Model.Order;
import com.example.mp_s27030.Model.OrderStatus;
import com.example.mp_s27030.Model.Person;
import com.example.mp_s27030.Model.SoundTechnician;
import com.example.mp_s27030.util.ObjectPlus;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.List;

/**
 * Controller for the Sound Technician Home View.
 * This class handles the initialization and interaction with the sound technician's home view,
 * including displaying orders, handling button actions, and navigating to order details.
 */
public class SoundTechnicianHomeView {


    public TableView<Order> OrderTable;
    public Button ProfileButton;
    public Button ClientsButton;
    public Button ItemsButton;
    public Button OrdersButton;
    public Button QuitButton;
    public Button NextButton;
    public TableColumn<Order, String> OrderIdColumn;
    public TableColumn<Order, String> ClientDetailsColumn;
    public TableColumn<Order, String> StatusColumn;
    public TableColumn<Order, String> DateColumn;
    private SoundTechnician soundTechnician;

    /**
     * Initializes the Sound Technician Home View.
     * This method is called when the view is loaded and sets up the initial state of the buttons.
     */
    public void initialize() {
        ProfileButton.setDisable(true);
        ClientsButton.setDisable(true);
        ItemsButton.setDisable(true);
    }

    /**
     * Sets the sound technician for this view and loads the associated data.
     *
     * @param soundTechnician the sound technician to set
     */
    public void setTechnician(SoundTechnician soundTechnician) {
        this.soundTechnician = soundTechnician;
        loadData();
    }

    /**
     * Loads the data for the sound technician's orders and populates the table view.
     * This method retrieves the orders from the sound technician and sets them in the table view.
     */
    private void loadData() {
        List<Order> orders = soundTechnician.getOrdersInSystemAndMyOrdersByDate();
        System.out.println(orders);
        ObservableList<Order> observableOrders = FXCollections.observableArrayList(orders);
        OrderTable.setItems(observableOrders);
        OrderIdColumn.setCellValueFactory(new PropertyValueFactory<>("orderID"));
        DateColumn.setCellValueFactory(cellValue -> {
            Order order = cellValue.getValue();
            if (order.getCreationDate() != null) {
                return new javafx.beans.property.SimpleStringProperty(order.getCreationDate().toLocalDate().toString());
            } else {
                return new javafx.beans.property.SimpleStringProperty("No Date");
            }
        });
        StatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        ClientDetailsColumn.setCellValueFactory(cellData -> {
            Order order = cellData.getValue();
            if (order.getClient() != null) {
                return new javafx.beans.property.SimpleStringProperty(order.getClient().getName() + " " + order.getClient().getSurname());
            } else {
                return new javafx.beans.property.SimpleStringProperty("No Client Assigned");
            }
        });
        OrderTable.getSortOrder().add(DateColumn);
    }

    /**
     * Handles the action of displaying the order details window when an order is selected.
     * <p>
     * This method retrieves the selected order from the OrderTable, loads the OrderDetails FXML view,
     * sets the selected order and sound technician in the controller, updates the order status to "In Progress",
     * and replaces the current scene root with the order details view. If no order is selected, it shows a warning alert.
     * </p>
     *
     * @param event the ActionEvent triggered by the user's interaction (e.g., button click)
     * @throws IOException if the FXML resource cannot be loaded
     */
    public void showOrderWindow(ActionEvent event) throws IOException {
        Order selectedOrder = OrderTable.getSelectionModel().getSelectedItem();
        if (selectedOrder != null) {
            URL url = getClass().getResource("/com/example/mp_s27030/OrderDetails.fxml");
            System.out.println("FXML URL: " + url);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();

            OrderDetailsController controller = loader.getController();
            controller.setOrder(selectedOrder);
            selectedOrder.setSoundTechnician(soundTechnician);
            selectedOrder.changeStatusInProgress();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(root);

            System.out.println("Selected Order: " + selectedOrder.getOrderID());
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Order Selected");
            alert.setHeaderText("Please select an order to view details.");
            alert.showAndWait();
        }
    }

    /**
     * Handles the quit application action triggered by the user.
     * <p>
     * Displays a confirmation dialog to ensure the user wants to exit the application.
     * If the user confirms, attempts to save application state via {@code ObjectPlus.saveExtensions()}.
     * Closes the current application window upon successful save.
     * </p>
     *
     * @param event the {@link ActionEvent} that triggered this method, typically from a UI control
     * @throws RuntimeException if an {@link IOException} occurs during the save operation
     */
    public void quitApp(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Exit Confirmation");
        alert.setHeaderText("Are you sure you want to exit the application?");

        if (alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            try {
                ObjectPlus.saveExtensions();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            stage.close();
        }
    }
}
