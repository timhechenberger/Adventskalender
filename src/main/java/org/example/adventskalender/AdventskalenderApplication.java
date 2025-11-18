package org.example.adventskalender;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.io.InputStream;

public class AdventskalenderApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(AdventskalenderApplication.class.getResource("Adventskalender-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 570);

        InputStream is = getClass().getResourceAsStream("/Icon.jpg");
        Image ico = new Image(is);
        stage.getIcons().add(ico);
        stage.setTitle("Adventskalender");

        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);


    }   

    public static void main(String[] args) {
        launch();
    }
}