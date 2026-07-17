package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.sql.*;

public class Login {
    @FXML
    public Label errortx;
    @FXML
    public Label usernamefield;

    @FXML
    public TextField nameField;

    @FXML
    public PasswordField password;


    public static String logedinname ="";

    @FXML
    public void gotologinEvent()
    {
        String givenname= nameField.getText();
        String givenpassword = password.getText();
        logedinname=givenname;
        System.out.println(givenname+" "+givenpassword);

          try{
              Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
              Statement statement=connection.createStatement();
              String qurey="SELECT * FROM user";
              ResultSet resultSet=statement.executeQuery(qurey);

              while (resultSet.next()){

                  String name= resultSet.getString("name");
                  String password= resultSet.getString("password");

                  if(givenname.equals(name) && givenpassword.equals(password)){

                      HelloApplication.changeScence("homepage");
                  }


              }
              errortx.setText("Error!!, Please enter correct username and password");

          }catch (SQLException e){
              e.printStackTrace();
              System.out.println("Failed SQL");
          }


    }

    public void gotoregister(){
        System.out.println("ok ok");

        HelloApplication.changeScence("register");


    }


}
