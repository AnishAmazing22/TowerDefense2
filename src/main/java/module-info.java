module com.example.towerdefense2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.towerdefense2 to javafx.fxml;
    exports com.example.towerdefense2;
}