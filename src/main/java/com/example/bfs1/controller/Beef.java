package com.example.bfs1.controller;
import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Beef {


    public javafx.scene.control.TextField beef1;
    public javafx.scene.control.TextField beef2;
    public javafx.scene.control.TextField beef3;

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
        String unit= beef1.getText();

        try{

            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Beef1','180','"+unit+"')";
            statement.execute(qurey);

            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("error");
        }
    }

    @FXML
    public void gotocart2()
    {
        System.out.println("success");
        String unit= beef2.getText();

        try{

            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Beef2','200','"+unit+"')";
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
        String unit= beef3.getText();

        try{

            Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
            Statement statement=connection.createStatement();
            String qurey ="INSERT INTO cartlist1 VALUES('Beef3','300','"+unit+"')";
            statement.execute(qurey);

            System.out.println("success");

        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("error");
        }
    }


}
