package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;

public class Payment {

    @FXML
    public void gotohome() {
        HelloApplication.changeScence("Homepage");
    }

    @FXML
   public void gotopayment() {
      alert();
    }

    public void alert() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Message");
        alert.setContentText("Successfully Payment");
        alert.showAndWait();
    }

}
