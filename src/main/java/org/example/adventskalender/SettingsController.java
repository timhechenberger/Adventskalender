package org.example.adventskalender;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.Console;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;


public class SettingsController implements Initializable {

    private Stage stage;
    private Scene scene;
    private Parent root;

    @FXML
    private Label songLabel;
    @FXML
    private Button playButton, pauseButton, resetButton, prevButton;

    private File directory;
    private File[] files;
    private ArrayList<File> songs;
    private int songNumber;



    private Media media;
    private MediaPlayer mediaPlayer;



    @Override
    public void initialize(URL arg0, ResourceBundle arg1)
    {

            String mediaPath = "C:\\Users\\timhe\\OneDrive - HTL Saalfelden\\3AHINF\\POS\\5-Adventskalender\\Adventskalender\\src\\main\\resources\\Music";
            songs = new ArrayList<File>();
            directory = new File(mediaPath);
            files = directory.listFiles();

            if(files != null)
            {
                for(File file: files)
                {
                    songs.add(file);
                }
            }

            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName());
    }


   public void pauseMedia() {
        mediaPlayer.pause();
    }
    public void playMedia() {
        mediaPlayer.play();
    }
    public void resetMedia() {
        mediaPlayer.seek(Duration.seconds(0));
    }
    public void NextMedia(){
        if(songNumber < songs.size()-1)
        {
            songNumber++;
            mediaPlayer.stop();
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName());
        }
        else
        {
            songNumber=0;
            mediaPlayer.stop();
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName());
        }
    }
    public void PrevMedia(){
        if(songNumber > 0)
        {
            songNumber--;
            mediaPlayer.stop();
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName());
        }
        else
        {
            songNumber= songs.size()-1;
            mediaPlayer.stop();
            media = new Media(songs.get(songNumber).toURI().toString());
            mediaPlayer = new MediaPlayer(media);
            songLabel.setText(songs.get(songNumber).getName());
        }
    }


    @FXML
    public void BackToAdventskalender(ActionEvent event) throws IOException {

        Parent root = FXMLLoader.load(AdventskalenderApplication.class.getResource("Adventskalender-view.fxml"));
        stage = (Stage)((Node)event.getSource()).getScene().getWindow();
        scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


}


