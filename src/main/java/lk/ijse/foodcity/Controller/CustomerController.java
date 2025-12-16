package lk.ijse.foodcity.Controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import lk.ijse.foodcity.dto.CustomerDTO;
import lk.ijse.foodcity.model.CustomerModel;
import lk.ijse.foodcity.db.DBConnection;

import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.ResourceBundle;

public class CustomerController implements Initializable {

    private final String CUSTOMER_ID_REGEX = "^[0-9]+$";
    private final String CUSTOMER_NAME_REGEX = "^[A-Za-z]{3,}$";
    private final String CUSTOMER_ADDRESS_REGEX = "^[A-Za-z0-9]{5,}$";
    private final String CUSTOMER_SALARY_REGEX = "^[0-9]{3,}$";

    private final CustomerModel customerModel = new CustomerModel();

    @FXML
    public TableView tblCustomer;
    @FXML
    public TableColumn colId;
    @FXML
    public TableColumn colName;
    @FXML
    public TableColumn colAddress;
    @FXML
    public TableColumn colSalary;

    @FXML
    private TextField idField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField salaryField;
    @FXML
    private TextArea addressField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("CustomerFXML loaded");

        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));

        loadCustomerTableOnAction();
    }

    @FXML
    private void saveCustomerOnAction(ActionEvent actionEvent) throws IOException {
        String name = nameField.getText().trim();
        String salary = salaryField.getText().trim();
        String address = addressField.getText().trim();

        System.out.println(name + " | " + address + " | " + salary);

        if (!name.matches(CUSTOMER_NAME_REGEX) || !salary.matches(CUSTOMER_SALARY_REGEX) || !address.matches(CUSTOMER_ADDRESS_REGEX)) {
            new Alert(Alert.AlertType.INFORMATION, "Invalid Input").show();
        } else {
            try {
                CustomerDTO customerDTO = new CustomerDTO(name, address, Double.parseDouble(salary));

                boolean result = customerModel.saveCustomer(customerDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Saved Successfully").show();
                    clearFields();
                    loadCustomerTableOnAction();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Customer Save Failed").show();
                }

            } catch (Exception e) {
                e.printStackTrace();
                new Alert(Alert.AlertType.ERROR, "Somthing Went Wrong").show();

            }
        }
    }

    @FXML
    private void searchCustomerOnAction(KeyEvent event) throws IOException {
        try {
            if (event.getCode() == KeyCode.ENTER) {
                String id = idField.getText();

                if (!id.matches(CUSTOMER_ID_REGEX)) {
                    new Alert(Alert.AlertType.ERROR, "Invalid ID").show();
                } else {
                    CustomerDTO customerDTO = customerModel.searchCustomer(id);

                    if (customerDTO != null) {
                        nameField.setText(customerDTO.getName());
                        salaryField.setText(String.valueOf(customerDTO.getSalary()));
                        addressField.setText(customerDTO.getAddress());
                    } else {
                        new Alert(Alert.AlertType.ERROR, "Customer Not Found").show();
                        clearFields();
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void updateCustomerOnAction() throws IOException {
        try {
            String id = idField.getText().trim();
            String name = nameField.getText().trim();
            String salary = salaryField.getText().trim();
            String address = addressField.getText().trim();

            if (!id.matches(CUSTOMER_ID_REGEX) || !name.matches(CUSTOMER_NAME_REGEX) || !salary.matches(CUSTOMER_SALARY_REGEX) || !address.matches(CUSTOMER_ADDRESS_REGEX)) {
                new Alert(Alert.AlertType.INFORMATION, "Invalid Input").show();
            } else {
                CustomerDTO customerDTO = new CustomerDTO(Integer.parseInt(id), name, address, Double.parseDouble(salary));

                boolean result = customerModel.updateCustomer(customerDTO);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Updated Successfully").show();
                    clearFields();
                    loadCustomerTableOnAction();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something Went Wrong").show();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something Went Wrong").show();
        }
    }

    @FXML
    public void deleteCustomerOnAction(ActionEvent actionEvent) {
        try {
            String id = idField.getText().trim();

            if (!id.matches(CUSTOMER_ID_REGEX)) {
                new Alert(Alert.AlertType.INFORMATION, "Invalid Input").show();
            } else {
                boolean result = customerModel.deleteCustomer(id);

                if (result) {
                    new Alert(Alert.AlertType.INFORMATION, "Customer Deleted Successfully").show();
                    clearFields();
                    loadCustomerTableOnAction();
                } else {
                    new Alert(Alert.AlertType.ERROR, "Something Went Wrong").show();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            new Alert(Alert.AlertType.ERROR, "Something Went Wrong").show();
        }
    }

    @FXML
    private void loadCustomerTableOnAction() {
        try {
            List<CustomerDTO> customerList = customerModel.getCustomers();
            ObservableList<CustomerDTO> obList = FXCollections.observableArrayList();

            obList.addAll(customerList);
            tblCustomer.setItems(obList);

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @FXML
    private void clearFields() {
        idField.clear();
        nameField.clear();
        salaryField.clear();
        addressField.clear();
    }


}
