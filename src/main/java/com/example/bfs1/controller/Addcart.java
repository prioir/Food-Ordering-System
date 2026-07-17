package com.example.bfs1.controller;

import com.example.bfs1.HelloApplication;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.value.ObservableValueBase;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

import java.net.URL;
import java.sql.*;
import java.util.ResourceBundle;

public class Addcart implements Initializable {

    @FXML
    public TextField removename;

    @FXML
    private TableView<Cartcls> addcarttable;

    @FXML
    private TableColumn<Cartcls, String> fdnamecolumn;

    @FXML
    private TableColumn<Cartcls, String> fdpricecolumn;

    @FXML
    private TableColumn<Cartcls, String> unitcolumn;

    @FXML
    private ObservableList<Cartcls> cartlist;


    @FXML
    public void gotopayment() {
        System.out.println("success");
        deleteitem();
        HelloApplication.changeScence("payment");
    }
    @FXML
    public void gotohome(){
        HelloApplication.changeScence("homepage");
    }

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
      fdnamecolumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getFdname()));
      fdpricecolumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getFdprice()));
      unitcolumn.setCellValueFactory(c->new SimpleStringProperty(c.getValue().getUnit()));

        cartlist= FXCollections.observableArrayList();
        getset();
        addcarttable.setItems(cartlist);


    }


    @FXML
    public void getset(){
        try {
            cartlist.clear();
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement= connection.createStatement();
            String qurey="SELECT*FROM cartlist1";
            ResultSet resultSet= statement.executeQuery(qurey);

            while(resultSet.next()){
                String fdname=resultSet.getString("fdname");
                String fdprice=resultSet.getString("fdprice");
                String unit=resultSet.getString("unit");
                cartlist.add(new Cartcls(fdname,fdprice,unit));
            }

        }catch (Exception ex){
            ex.printStackTrace();
            System.out.println("failed");
        }

    }

    @FXML
    public void deleteitem() {
        try {
            cartlist.clear();
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement= connection.createStatement();
            String qurey="TRUNCATE TABLE cartlist1";
            statement.execute(qurey);
        }catch (Exception ex){
            ex.printStackTrace();
            System.out.println("failed");
        }

    }

    @FXML
    public void removeevent() {
        String dname=removename.getText();

        try{
            Connection connection= DriverManager.getConnection("jdbc:mysql://localhost/foodproject2","root","r1o1u1f1e1#@");
            Statement statement= connection.createStatement();
            String qurey="TRUNCATE TABLE cartlist1 WHERE name='"+dname+"'";
            statement.execute(qurey);
        }catch(SQLException ex){
            ex.printStackTrace();
            System.out.println("failed");
        }
    }


}
