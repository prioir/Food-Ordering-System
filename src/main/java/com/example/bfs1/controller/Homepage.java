package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;

public class Homepage implements Initializable {

    @FXML
    public Label namelabel;


    @FXML
    void gologoutevent() {
        HelloApplication.changeScence("login");

    }

    @FXML
    public void gotoaddcart(){
        HelloApplication.changeScence("addcart");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        namelabel.setText(Login.logedinname);
    }

    @FXML
    public void gotorice(){
        HelloApplication.changeScence("rice");
    }

    @FXML
    public void gotochicken(){
        HelloApplication.changeScence("chicken");
    }


    @FXML
    public void gotobeef(){
        HelloApplication.changeScence("beef");
    }


    @FXML
    public void gotofish(){
        HelloApplication.changeScence("fish");
    }

}

