package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.fxml.FXML;

import java.awt.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Chicken {

    @FXML
    public javafx.scene.control.TextField chicken1;
    @FXML
    public javafx.scene.control.TextField chicken2;
    @FXML
    public javafx.scene.control.TextField chicken3;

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
       String unit=chicken1.getText();

       try{

           Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
           Statement statement=connection.createStatement();
           String qurey ="INSERT INTO cartlist1 VALUES('Chicken1','120','"+unit+"')";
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
       String unit= chicken2.getText();

       try{

           Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
           Statement statement=connection.createStatement();
           String qurey ="INSERT INTO cartlist1 VALUES('Chicken2','100','"+unit+"')";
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
       String unit= chicken3.getText();
       System.out.println("success");

       try{

           Connection connection=DriverManager.getConnection("jdbc:mysql://localhost/foodproject2", "root", "r1o1u1f1e1#@");
           Statement statement=connection.createStatement();
           String qurey ="INSERT INTO cartlist1 VALUES('Chicken3','80','"+unit+"')";
           statement.execute(qurey);

           System.out.println("success");

       }catch(SQLException ex){
           ex.printStackTrace();
           System.out.println("error");
       }
   }
}
