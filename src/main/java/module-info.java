module com.example.mavenoodfinalproject {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;
    requires java.desktop;

    opens UiTempProject to javafx.graphics, javafx.fxml;
    exports UiTempProject;
}