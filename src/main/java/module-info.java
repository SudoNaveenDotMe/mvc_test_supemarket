module lk.ijse.foodcity {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.base;
    requires java.desktop;
    requires javafx.graphics;
    requires mysql.connector.j;


    opens lk.ijse.foodcity to javafx.fxml;
    exports lk.ijse.foodcity;
    exports lk.ijse.foodcity.Controller;
    opens lk.ijse.foodcity.Controller to javafx.fxml;
    exports lk.ijse.foodcity.dto;
    opens lk.ijse.foodcity.dto to javafx.fxml;
    exports lk.ijse.foodcity.model;
    opens lk.ijse.foodcity.model to javafx.fxml;
    exports lk.ijse.foodcity.dto.tm;
}