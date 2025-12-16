package lk.ijse.foodcity.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import lk.ijse.foodcity.dto.CustomerDTO;
import lk.ijse.foodcity.dto.ItemDTO;
import lk.ijse.foodcity.dto.OrderDTO;
import lk.ijse.foodcity.dto.OrderItemDTO;
import lk.ijse.foodcity.dto.tm.OrderItemTM;
import lk.ijse.foodcity.model.CustomerModel;
import lk.ijse.foodcity.model.ItemModel;
import lk.ijse.foodcity.model.OrderModel;

import java.net.URL;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ResourceBundle;

/**
 * SQL query for the order table creation
 * ======================================
 * CREATE TABLE `order` (
 * id INT PRIMARY KEY AUTO_INCREMENT,
 * date DATE NOT NULL,
 * customer_id INT NOT NULL,
 * FOREIGN KEY (customer_id) REFERENCES customer(id)
 * );
 * <p>
 * SQL query for the order item table creation
 * ===========================================
 * CREATE TABLE order_item (
 * id INT AUTO_INCREMENT PRIMARY KEY,
 * order_id INT NOT NULL,
 * item_id INT NOT NULL,
 * qty INT NOT NULL,
 * price DECIMAL(10,2) NOT NULL,
 * FOREIGN KEY (order_id) REFERENCES order(id),
 * FOREIGN KEY (item_id) REFERENCES item(id)
 * );
 *
 */

public class OrderController implements Initializable {
    private final CustomerModel customerModel = new CustomerModel();
    private final ItemModel itemModel = new ItemModel();
    private final OrderModel orderModel = new OrderModel();

    @FXML
    public Label customerNameLabel;
    @FXML
    public Label customerAddressLabel;
    @FXML
    public Label customerSalaryLabel;
    @FXML
    public Label itemNameLabel;
    @FXML
    public Label itemQtyLabel;
    @FXML
    public Label itemPriceLabel;
    @FXML
    public TextField qtyField;
    @FXML
    public TableView<OrderItemTM> orderTable;
    @FXML
    public TableColumn<OrderItemTM, Integer> colIndex;
    @FXML
    public TableColumn<OrderItemTM, String> colItemName;
    @FXML
    public TableColumn<OrderItemTM, Integer> colQty;
    @FXML
    public TableColumn<OrderItemTM, Double> colUnitPrice;
    @FXML
    public TableColumn<OrderItemTM, Double> colTotalPrice;
    @FXML
    public TableColumn<OrderItemTM, Object> colAction;
    @FXML
    public Label totalLabel;
    ObservableList<OrderItemTM> obList = FXCollections.observableArrayList();
    @FXML
    private ComboBox<String> comboCustomerId;
    @FXML
    private ComboBox<String> comboItemId;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        loadCustomerIds();
        loadItemIds();
    }

    private void loadCustomerIds() {

        try {

            List<String> customerIdList = customerModel.getAllCustomerIds();

            ObservableList<String> obList = FXCollections.observableArrayList();

            obList.addAll(customerIdList);

            comboCustomerId.setItems(obList);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }

    }

    private void loadItemIds() {

        try {

            List<String> itemIdList = itemModel.getAllItemIds();

            ObservableList<String> obList = FXCollections.observableArrayList();

            obList.addAll(itemIdList);

            comboItemId.setItems(obList);

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something went wrong!").show();
        }

    }

    public void selectCustomerOnAction(ActionEvent actionEvent) {
        String selectedItem = comboCustomerId.getSelectionModel().getSelectedItem();
        System.out.println("SELECTED ITEM " + selectedItem);

        try {
            CustomerDTO customerDTO = customerModel.searchCustomer(selectedItem);
            customerNameLabel.setText(customerDTO.getName());
            customerAddressLabel.setText(customerDTO.getAddress());
            customerSalaryLabel.setText(String.valueOf(customerDTO.getSalary()));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public void selectItemOnAction(ActionEvent actionEvent) {
        String selectedItem = comboItemId.getSelectionModel().getSelectedItem();
        System.out.println("SELECTED ITEM " + selectedItem);

        try {
            ItemDTO itemDTO = itemModel.searchItem(selectedItem);
            itemNameLabel.setText(itemDTO.getName());
            itemQtyLabel.setText(String.valueOf(itemDTO.getQty()));
            itemPriceLabel.setText(String.valueOf(itemDTO.getPrice()));

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void resetOnAction(ActionEvent actionEvent) {
        comboCustomerId.getSelectionModel().clearSelection();
        comboItemId.getSelectionModel().clearSelection();

        comboCustomerId.setValue(null);
        comboItemId.setValue(null);

        // Reset Customer Labels
        customerNameLabel.setText("");
        customerAddressLabel.setText("");
        customerSalaryLabel.setText("");

        // Reset Item Labels
        itemNameLabel.setText("");
        itemQtyLabel.setText("");
        itemPriceLabel.setText("");

        //Reset Qty Field
        qtyField.clear();

    }

    public void addToCartOnAction(ActionEvent actionEvent) {

        String itemId = comboItemId.getSelectionModel().getSelectedItem();
        String itemName = itemNameLabel.getText();
        String itemQty = itemQtyLabel.getText();
        String itemPrice = itemPriceLabel.getText();
        String orderQty = qtyField.getText();

        double total = Double.parseDouble(itemPrice) * Integer.parseInt(orderQty);

        if (Integer.parseInt(itemQty) >= Integer.parseInt(orderQty)) {
            OrderItemTM orderItemTM = new OrderItemTM(
                    Integer.parseInt(itemId),
                    itemName,
                    Double.parseDouble(itemPrice),
                    Integer.parseInt(orderQty),
                    total
            );

            obList.add(orderItemTM);
            orderTable.setItems(obList);

            colIndex.setCellValueFactory(new PropertyValueFactory<>("itemId"));
            colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
            colQty.setCellValueFactory(new PropertyValueFactory<>("orderQty"));
            colUnitPrice.setCellValueFactory(new PropertyValueFactory<>("unitPrice"));
            colTotalPrice.setCellValueFactory(new PropertyValueFactory<>("itemTotal"));

            loadOrderItemTbl();
        } else {
            new Alert(Alert.AlertType.ERROR, "Wrong Qty").show();
        }


    }

    private void loadOrderItemTbl() {
        orderTable.setItems(obList);

        double total = 0.0;
        for (OrderItemTM orderItemTM : obList) {
            total += orderItemTM.getItemTotal();
        }

        totalLabel.setText(String.valueOf(total));
    }

    @FXML
    private void placeOrderOnAction(ActionEvent actionEvent) {
        try {
            String selectedCustomerId = comboCustomerId.getSelectionModel().getSelectedItem();

            //OrderItemObList
            List<OrderItemDTO> orderItems = new ArrayList<>();

            for (OrderItemTM orderItemTM : obList) {
                //public OrderItemDTO(int itemId, int qty, double price)
                OrderItemDTO orderItemDTO = new OrderItemDTO(orderItemTM.getItemId(),
                        orderItemTM.getOrderQty(),
                        orderItemTM.getUnitPrice()
                );
                orderItems.add(orderItemDTO);
            }

            //public OrderDTO(int customerId, Date orderDate, List<OrderItemDTO> orderItems)
            OrderDTO orderDTO = new OrderDTO(Integer.parseInt(selectedCustomerId),
                    new Date(),
                    orderItems
            );

            boolean isSuccess = orderModel.placeOrder(orderDTO);

            if (isSuccess) {
                new Alert(Alert.AlertType.INFORMATION, "Order Placed Successfully").show();
            }

        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something Went Wrong!!");
        }
    }
}
