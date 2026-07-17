package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Rice {

    @FXML
    public javafx.scene.control.TextField rice1;
    @FXML
    public javafx.scene.control.TextField rice2;
    @FXML
    public javafx.scene.control.TextField rice3;

    @FXML
    public void gotohome(){
        HelloApplication.changeScence("homepage");
    }

    @FXML
    public void gotoaddcart(){
        HelloApplication.changeScence("addcart");
    }

    @FXML
    public void gotocart1(){
        System.out.println("success");
        String unit= rice1.getText();
        System.out.println("success");

        try{

            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Rice1','100','"+unit+"')";
            statement.execute(qurey);

            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("error");
        }
    }

    @FXML
    public void gotocart2(){
        System.out.println("success");
        String unit= rice2.getText();
        System.out.println("success");

        try{

            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Rice','80','"+unit+"')";
            statement.execute(qurey);

            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("error");
        }
    }

    @FXML
    public void gotocart3(){
        System.out.println("success");
        String unit= rice3.getText();
        System.out.println("success");

        try{

            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Rice','120','"+unit+"')";
            statement.execute(qurey);

            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("error");
        }
    }



}
