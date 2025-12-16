package lk.ijse.foodcity.Controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.foodcity.db.DBConnection;
import lk.ijse.foodcity.dto.ItemDTO;
import lk.ijse.foodcity.model.CustomerModel;
import lk.ijse.foodcity.model.ItemModel;

import java.net.URL;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.ResourceBundle;

public class ItemController implements Initializable {

    private final ItemModel itemModel = new ItemModel();

    @FXML
    public TextField idField;
    @FXML
    public TextField nameField;
    @FXML
    public TextField priceField;
    @FXML
    public TextField qtyField;

    @FXML
    public TableView tblItem;
    @FXML
    public TableColumn colId;
    @FXML
    public TableColumn colName;
    @FXML
    public TableColumn colPrice;
    @FXML
    public TableColumn colQty;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("ItemFXML loaded");
    }

    @FXML
    public void saveItemOnAction(ActionEvent actionEvent) {
        String name = nameField.getText().trim();
        double price = Double.parseDouble(priceField.getText());
        int qty = Integer.parseInt(qtyField.getText());

        try {
            ItemDTO itemDTO = new ItemDTO(name, price, qty);
            boolean result = itemModel.saveItem(itemDTO);

            if (result) {
                new Alert(Alert.AlertType.CONFIRMATION, "Item Saved!!").show();
                clearFields();
            } else {
                new Alert(Alert.AlertType.WARNING, "Item Not Saved!!").show();
            }
        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Something Wrong!!").show();
            ex.printStackTrace();
        }

    }

    @FXML
    public void updateItemOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void deleteItemOnAction(ActionEvent actionEvent) {
    }

    @FXML
    public void searchItemOnAction(KeyEvent keyEvent) throws SQLException {
        try {
            if (keyEvent.getCode() == KeyCode.ENTER) {
                String id = String.valueOf(idField.getText());

                ItemDTO itemDTO = itemModel.searchItem(id);

                if (itemDTO != null) {
                    nameField.setText(itemDTO.getName());
                    priceField.setText(String.valueOf(itemDTO.getPrice()));
                    qtyField.setText(String.valueOf(itemDTO.getQty()));
                } else {
                    new Alert(Alert.AlertType.ERROR, "Item Not Found").show();
                }
            }

        } catch (Exception ex) {
            new Alert(Alert.AlertType.ERROR, "Something went wrong").show();
            ex.printStackTrace();
        }
    }

    @FXML
    private void clearFields() {
        idField.clear();
        nameField.clear();
        priceField.clear();
        qtyField.clear();
    }
}
