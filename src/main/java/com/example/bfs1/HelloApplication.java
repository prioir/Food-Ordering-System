package com.example.bfs1;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloApplication extends Application {
    static Stage stage;
    @Override
    public void start(Stage stage) throws IOException {
        this.stage= stage;
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 300, 500);
        stage.setTitle("Food Order System");
        stage.setScene(scene);
        stage.show();
    }
    public static void changeScence(String fxml){

     try {
         FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource(fxml + ".fxml"));
         Scene scene = new Scene(fxmlLoader.load(), 300, 500);
         stage.setScene(scene);
     }
     catch(IOException ex){
         System.out.println("Failed");
         ex.printStackTrace();

        }
     }
}
