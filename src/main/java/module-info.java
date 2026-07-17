module com.example.bfs1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires java.desktop;


    opens com.example.bfs1 to javafx.fxml;
    exports com.example.bfs1;

    opens com.example.bfs1.controller to javafx.fxml;
    exports com.example.bfs1.controller;
}