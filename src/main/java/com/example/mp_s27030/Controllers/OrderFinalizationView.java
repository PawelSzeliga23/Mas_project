package com.example.mp_s27030.Controllers;

import com.example.mp_s27030.Controllers.OrderDetailsController;
import com.example.mp_s27030.Controllers.SoundTechnicianHomeView;
import com.example.mp_s27030.HelloApplication;
import com.example.mp_s27030.Model.*;
import com.example.mp_s27030.util.ObjectPlus;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller for the Order Finalization View.
 * This class handles the finalization of an order, including adding items, removing items,
 * and completing the order.
 */
public class OrderFinalizationView {
    private Order order;
    private List<Item> items;
    public TextArea descriptionTextArea;
    public ListView<Item> SystemItemList;
    public ChoiceBox<String> itemClassMenuBox;
    public Button showItemDetailsButton;
    public TextField QuantityTextField;
    public Button AddButton;
    public Button removeButton;
    public ListView<OrderLine> OrderItemsList;
    public ChoiceBox<String> ItemsInOrderClassMenuBox;
    public TextField TotalPriceTextField;
    public Button backButton;
    public Button CompleteButton;

    /**
     * Initializes the Order Finalization View.
     * This method is called when the view is loaded and sets up the initial state of the components.
     */
    public void initialize() {
        descriptionTextArea.setEditable(false);
        TotalPriceTextField.setEditable(false);
        TotalPriceTextField.setText("0.00");
        ItemsInOrderClassMenuBox.getItems().addAll("All", "Passive Speaker", "Active Speaker", "Amplifier", "Cable");
        itemClassMenuBox.getItems().addAll("All", "Passive Speaker", "Active Speaker", "Amplifier", "Cable");
        itemClassMenuBox.getSelectionModel().select("All");
        ItemsInOrderClassMenuBox.getSelectionModel().select("All");
        ItemsInOrderClassMenuBox.valueProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                switch (newValue) {
                    case "All" -> OrderItemsList.getItems().setAll(order.getOrderLines());
                    case "Passive Speaker" ->
                            OrderItemsList.getItems().setAll(order.getOrderLines().stream()
                                    .filter(line -> line.getItem() instanceof PassiveSpeaker)
                                    .collect(Collectors.toList()));
                    case "Active Speaker" ->
                            OrderItemsList.getItems().setAll(order.getOrderLines().stream()
                                    .filter(line -> line.getItem() instanceof ActiveSpeaker)
                                    .collect(Collectors.toList()));
                    case "Amplifier" ->
                            OrderItemsList.getItems().setAll(order.getOrderLines().stream()
                                    .filter(line -> line.getItem() instanceof Amplifier)
                                    .collect(Collectors.toList()));
                    case "Cable" ->
                            OrderItemsList.getItems().setAll(order.getOrderLines().stream()
                                    .filter(line -> line.getItem() instanceof Cable)
                                    .collect(Collectors.toList()));
                }
            }
        });
        itemClassMenuBox.valueProperty().addListener(((observable, oldValue, newValue) -> {
            if (newValue != null) {
                switch (newValue) {
                    case "All" -> SystemItemList.getItems().setAll(items);
                    case "Passive Speaker" ->
                            SystemItemList.getItems().setAll(ObjectPlus.getExtensions(PassiveSpeaker.class));
                    case "Active Speaker" ->
                            SystemItemList.getItems().setAll(ObjectPlus.getExtensions(ActiveSpeaker.class));
                    case "Amplifier" -> SystemItemList.getItems().setAll(ObjectPlus.getExtensions(Amplifier.class));
                    case "Cable" -> SystemItemList.getItems().setAll(ObjectPlus.getExtensions(Cable.class));
                }
            }
        }));
        SystemItemList.setCellFactory(listView -> new ListCell<Item>() {
            @Override
            protected void updateItem(Item item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    if (item instanceof Speaker) {
                        setText(item.getName() + " - " + item.getPrice() + "PLN, " + item.getQuantity() + "szt. " + item.getStatus() + " (" + item.getClass().getSimpleName() + ") " + " (" + ((Speaker) item).getDesign().getClass().getSimpleName() + ") ");
                    } else {
                        setText(item.getName() + " - " + item.getPrice() + "PLN, " + item.getQuantity() + "szt. " + item.getStatus() + " (" + item.getClass().getSimpleName() + ")");
                    }
                }
            }
        });
    }

    /**
     * Shows the details of the selected item in a dialog.
     * If no item is selected, it shows a warning alert.
     *
     * @param event the action event triggered by the button click
     */
    public void showDetails(ActionEvent event) {
        Item selectedItem = SystemItemList.getSelectionModel().getSelectedItem();
        if (selectedItem != null) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Item Details");
            alert.setHeaderText(selectedItem.getSerialNumber() + " - " + selectedItem.getName() + " (" + selectedItem.getClass().getSimpleName() + ")");
            TextArea textArea = new TextArea(selectedItem.toString());
            textArea.setWrapText(true);
            textArea.setEditable(false);
            textArea.setPrefWidth(500);
            textArea.setPrefHeight(500);
            textArea.setStyle("-fx-font-size: 16px;");
            alert.getDialogPane().setContent(textArea);
            alert.showAndWait();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Item Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select an item to view details.");
            alert.showAndWait();
        }
    }

    /**
     * Adds the selected item to the order with the specified quantity.
     * Validates the input and shows appropriate alerts for invalid cases.
     *
     * @param event the action event triggered by the button click
     */
    public void addToOrder(ActionEvent event) {
        if (QuantityTextField.getText() == null || QuantityTextField.getText().isBlank()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Quantity");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a valid quantity.");
            alert.showAndWait();
            return;
        } else if (SystemItemList.getSelectionModel().getSelectedItem() == null ||
                SystemItemList.getSelectionModel().getSelectedItem().getQuantity() <= 0 || SystemItemList.getSelectionModel().getSelectedItem().getStatus() != ItemStatus.IN_STOCK) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Item Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select an item in stock to add to the order.");
            alert.showAndWait();
            return;
        } else if (Integer.parseInt(QuantityTextField.getText()) > SystemItemList.getSelectionModel().getSelectedItem().getQuantity()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Quantity");
            alert.setHeaderText(null);
            alert.setContentText("The quantity exceeds the available stock for the selected item.");
            alert.showAndWait();
            return;
        } else if (Integer.parseInt(QuantityTextField.getText()) <= 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Invalid Quantity");
            alert.setHeaderText(null);
            alert.setContentText("Please enter a positive quantity.");
            alert.showAndWait();
            return;

        }
        try {
            order.addItem(SystemItemList.getSelectionModel().getSelectedItem(), Integer.parseInt(QuantityTextField.getText()));
        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Adding Item");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
            return;
        }
        QuantityTextField.setText("");
        loadData();
    }

    /**
     * Removes the selected item from the order.
     * If no item is selected, it shows a warning alert.
     *
     * @param event the action event triggered by the button click
     */
    public void removeFromOrder(ActionEvent event) {
        OrderLine selectedOrderLine = OrderItemsList.getSelectionModel().getSelectedItem();
        if (selectedOrderLine != null) {
            selectedOrderLine.removeObjectFromExtension();
            OrderItemsList.getItems().remove(selectedOrderLine);
            loadData();
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Item Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select an item from the order to remove.");
            alert.showAndWait();
        }
    }

    public void goBack(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("/com/example/mp_s27030/OrderDetails.fxml"));
            Parent root = loader.load();
            OrderDetailsController controller = loader.getController();
            controller.setOrder(order);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setWidth(815);
            stage.getScene().setRoot(root);
            ObjectPlus.saveExtensions();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Completes the order and navigates back to the Sound Technician Home View.
     * If the order has no items, it shows a warning alert.
     *
     * @param event the action event triggered by the button click
     */
    public void completeOrder(ActionEvent event) {
        if (OrderItemsList.getItems().isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Empty Order");
            alert.setHeaderText(null);
            alert.setContentText("You cannot complete an order without items.");
            alert.showAndWait();
            return;
        }
        order.completeOrder();
        try {

            URL url = getClass().getResource("/com/example/mp_s27030/SoundTechnicianHomeView.fxml");
            System.out.println("FXML URL: " + url);
            FXMLLoader loader = new FXMLLoader(url);
            Parent root = loader.load();

            SoundTechnicianHomeView controller = loader.getController();
            controller.setTechnician(order.getSoundTechnician());

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setWidth(815);
            stage.getScene().setRoot(root);
            ObjectPlus.saveExtensions();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets the order for this view and loads the data.
     *
     * @param order the order to set
     */
    public void setOrder(Order order) {
        this.order = order;
        loadData();
    }

    /**
     * Loads the data for the order finalization view.
     * This method retrieves all items in stock, sets the description and total price fields,
     * and populates the item lists based on the selected item class.
     */
    private void loadData() {
        items = Item.getAllItemsInStock();
        if (order != null) {
            descriptionTextArea.setText(order.getDescription());
            TotalPriceTextField.setText(String.format("%.2f", order.getTotalPrice()));
        }
        if (items != null) {
            switch (itemClassMenuBox.getValue()) {
                case "All" -> SystemItemList.getItems().setAll(items);
                case "Passive Speaker" ->
                        SystemItemList.getItems().setAll(ObjectPlus.getExtensions(PassiveSpeaker.class));
                case "Active Speaker" ->
                        SystemItemList.getItems().setAll(ObjectPlus.getExtensions(ActiveSpeaker.class));
                case "Amplifier" -> SystemItemList.getItems().setAll(ObjectPlus.getExtensions(Amplifier.class));
                case "Cable" -> SystemItemList.getItems().setAll(ObjectPlus.getExtensions(Cable.class));
            }
        }
        List<OrderLine> orderLines = order != null ? order.getOrderLines() : List.of();
        if (orderLines != null && !orderLines.isEmpty()) {
            OrderItemsList.getItems().clear();
            OrderItemsList.getItems().addAll(orderLines);
            OrderItemsList.setCellFactory(listView -> new ListCell<OrderLine>() {
                @Override
                protected void updateItem(OrderLine orderLine, boolean empty) {
                    super.updateItem(orderLine, empty);
                    if (empty || orderLine == null) {
                        setText(null);
                    } else {
                        setText(orderLine.getItem().getName() + " - " + orderLine.getQuantity() + "szt. " + orderLine.getItem().getPrice() + "PLN");
                    }
                }
            });
        }



    }
}
