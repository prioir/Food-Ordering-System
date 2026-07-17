package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Fish {

    @FXML
    public TextField fish1;
    @FXML
    public TextField fish2;
    @FXML
    public TextField fish3;

    @FXML
    public void gotohome(){
        HelloApplication.changeScence("homepage");
    }

    @FXML
    public void addcart(){
        HelloApplication.changeScence("addcart");
    }

    @FXML
    public void gotocart1(){
        String unit=fish1.getText();

        try{
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey="INSERT INTO cartlist1 VALUES ('Fish1','60','"+unit+"')";
            statement.execute(qurey);
            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("failed");
        }

    }
    @FXML
    public void gotocart2(){
        String unit=fish2.getText();

        try{
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey="INSERT INTO cartlist1 VALUES ('Fish2','60','"+unit+"')";
            statement.execute(qurey);
            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("failed");
        }
    }
    @FXML
    public void gotocart3(){
        String unit=fish3.getText();

        try{
            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey="INSERT INTO cartlist1 VALUES ('Fish1','60','"+unit+"')";
            statement.execute(qurey);
            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("failed");
        }
    }


}
