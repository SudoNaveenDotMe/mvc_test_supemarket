package lk.ijse.foodcity.Controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import lk.ijse.foodcity.App;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class LayoutController implements Initializable {

    @FXML
    private AnchorPane mainContent;
    @FXML

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        System.out.println("Layout Loaded!!");
    }

    @FXML
    private void clickCustomerNav() throws IOException {
        Parent customerFXML = App.loadFXML("Customer");
        mainContent.getChildren().setAll(customerFXML);
    }

    @FXML
    private void clickItemNav() throws IOException {
        Parent itemFXML = App.loadFXML("Item");
        mainContent.getChildren().setAll(itemFXML);
    }

    @FXML
    private void clickOrderNav() throws IOException {
        Parent orderFXML = App.loadFXML("Order");
        mainContent.getChildren().setAll(orderFXML);
    }
}
