package org.example.adventskalender;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.MouseEvent;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;
import javafx.util.Duration;


import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class AdventskalenderTürController implements Initializable {

    @FXML
    private MediaView mediaView;
    @FXML
    private Button pauseButton, playButton, resetButton;
    @FXML
    private Label InputDoor;
    private File file;
    private Media media;
    private MediaPlayer mediaPlayer;
    private String _url = "";
    private Stage stage;
    private Scene scene;
    private Parent root;

    @Override
    public void initialize(URL Url ,ResourceBundle arg1) {

        _url = myURL.getInstance().GetUrl();
        String mediaPath = _url;

        String[] parts = mediaPath.split("/mp4/");
        if (parts.length > 1) {
            mediaPath = "/mp4/" + parts[1];
        }

        if(_url.isEmpty())
        {

        }
        else
        {
            Media media = new Media(getClass().getResource(mediaPath).toString());
            mediaPlayer = new MediaPlayer(media);
            mediaView.setMediaPlayer(mediaPlayer);
        }

    }

    // /mp4/1.mp4
    public void pauseMedia() {
        mediaPlayer.pause();
    }
    public void playMedia() {
        mediaPlayer.play();
    }
    public void resetMedia() {
        mediaPlayer.seek(Duration.seconds(0.0));
    }

    @FXML
    public void BackToAdventskalender(ActionEvent event) throws IOException{

        Parent root = FXMLLoader.load(AdventskalenderApplication.class.getResource("Adventskalender-view.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    public void displayName(String DoorNumber)
    {
        InputDoor.setText(DoorNumber);
    }

    public void SetUrl(String url)
    {
        _url = url;

        String[] parts = _url.split("/mp4/");
        if (parts.length > 1) {
            _url = "/mp4/" + parts[1];
        }
      //  System.out.print(_url);
    }

    public String SetDoor(String url, String title)
    {
           AdventskalenderTür door = new AdventskalenderTür(url,title);
            _url = door.get_url();
            return _url;
    }




















   /* public void setAdventskalenderTür(AdventskalenderTür adventskalenderTür) {
        this.adventskalenderTür = adventskalenderTür;

        // Hier den Medieninhalt basierend auf dem AdventskalenderTür-Objekt laden und anzeigen
        String mediaPath = adventskalenderTür.getMediaPath();
        Media media = new Media(getClass().getResource(mediaPath).toExternalForm());
        MediaPlayer mediaPlayer = new MediaPlayer(media);
        mediaView.setMediaPlayer(mediaPlayer);*/
}
