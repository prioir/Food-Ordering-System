package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Registration {

    @FXML
    public TextField nameField;

    @FXML
    public TextField mobileField;

    @FXML
    public PasswordField passwordField;

   @FXML
    public void gotologinevent(){
       HelloApplication.changeScence("login");
   }

   @FXML
    public  void registrationEvent(){

       String name = nameField.getText();
       String mobile = mobileField.getText();
       String password = passwordField.getText();

       System.out.println("success");
       HelloApplication.changeScence("login");
       try{
           Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
           Statement statement=connection.createStatement();
           String qurey="INSERT INTO user VALUES ('"+name+"','"+mobile+"','"+password+"')";
           statement.execute(qurey);

           alert();

       }catch(SQLException ex){
           ex.printStackTrace();
           System.out.println("failed");
       }

   }

    public void alert() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Message");
        alert.setContentText("Successfully Register");
        alert.showAndWait();
    }


}
