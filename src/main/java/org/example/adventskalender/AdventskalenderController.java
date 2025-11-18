package org.example.adventskalender;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.*;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;

public class AdventskalenderController {
    private Stage stage;
    private Parent root;
    private Scene scene;

    private ArrayList<AdventskalenderTür> adventskalender = new ArrayList<>();
    private ArrayList<String> arrayList = new ArrayList<>();

    public void initialize() {
        // scene = new Scene(root, 800, 570);
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/1.mp4")), "Tür1"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/2.mp4")), "Tür2"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/3.mp4")), "Tür3"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/4.mp4")), "Tür4"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/5.mp4")), "Tür5"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/6.mp4")), "Tür6"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/7.mp4")), "Tür7"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/8.mp4")), "Tür8"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/9.mp4")), "Tür9"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/10.mp4")), "Tür10"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/11.mp4")), "Tür11"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/12.mp4")), "Tür12"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/13.mp4")), "Tür13"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/14.mp4")), "Tür14"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/15.mp4")), "Tür15"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/16.mp4")), "Tür16"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/17.mp4")), "Tür17"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/18.mp4")), "Tür18"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/19.mp4")), "Tür19"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/20.mp4")), "Tür20"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/21.mp4")), "Tür21"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/22.mp4")), "Tür22"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/23.mp4")), "Tür23"));
        adventskalender.add(new AdventskalenderTür(String.valueOf(this.getClass().getResource("/mp4/24.mp4")), "Tür24"));

        arrayList.add(0, "Tür1");
        arrayList.add(1, "Tür2");
        arrayList.add(2, "Tür3");
        arrayList.add(3, "Tür4");
        arrayList.add(4, "Tür5");
        arrayList.add(5, "Tür6");
        arrayList.add(6, "Tür7");
        arrayList.add(7, "Tür8");
        arrayList.add(8, "Tür9");
        arrayList.add(9, "Tür10");
        arrayList.add(10, "Tür11");
        arrayList.add(11, "Tür12");
        arrayList.add(12, "Tür13");
        arrayList.add(13, "Tür14");
        arrayList.add(14, "Tür15");
        arrayList.add(15, "Tür16");
        arrayList.add(16, "Tür17");
        arrayList.add(17, "Tür18");
        arrayList.add(18, "Tür19");
        arrayList.add(19, "Tür20");
        arrayList.add(20, "Tür21");
        arrayList.add(21, "Tür22");
        arrayList.add(22, "Tür23");
        arrayList.add(23, "Tür24");

    }

    @FXML
    public void SetMouseSnowMan(MouseEvent event) {
        scene.setCursor(new ImageCursor(new Image(String.valueOf(this.getClass().getResource("/SnowMan.png"))), 24, 24));
    }

    @FXML
    public void SetMouseStar(MouseEvent event) {
        scene.setCursor(new ImageCursor(new Image(String.valueOf(this.getClass().getResource("/Star.png"))), 24, 24));
    }

    @FXML
    public void SetMouseMistlezweig(MouseEvent event) {
        scene.setCursor(new ImageCursor(new Image(String.valueOf(this.getClass().getResource("/Mistlezweig.png"))), 24, 24));
    }


    @FXML
    public void OpenSettings(ActionEvent event) throws IOException {
        FXMLLoader FxmlLoader = new FXMLLoader(getClass().getResource("Settings-view.fxml"));
        root = FxmlLoader.load();
        SettingsController settingsController = FxmlLoader.getController();
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void OpenAdventskalender(ActionEvent event) throws IOException {
        Parent root = FXMLLoader.load(AdventskalenderApplication.class.getResource("Adventskalender-view.fxml"));
        stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        scene = new Scene(root, 800, 570);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void TürClicked(MouseEvent event) throws IOException {
        String doorID = String.valueOf(((Pane) (event.getSource())).getId());

        for (AdventskalenderTür door : adventskalender) {
            if (door.get_doorTitel().equals(doorID)) {
                String url = door.get_url();
                myURL.getInstance().SetUrl(url);

                FXMLLoader FxmlLoader = new FXMLLoader(getClass().getResource("Türchen-view.fxml"));
                root = FxmlLoader.load();
                AdventskalenderTürController TürchenController = FxmlLoader.getController();
                TürchenController.displayName(doorID);

                stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            }
        }
    }



}