package org.example;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(App.class.getResource("primary.fxml"));
        stage.setScene(new Scene(loader.load(), 900, 600));
        stage.setTitle("Auction System");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}