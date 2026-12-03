module com.example.mavenoodfinalproject {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.mavenoodfinalproject to javafx.fxml;
    exports com.example.mavenoodfinalproject;
}