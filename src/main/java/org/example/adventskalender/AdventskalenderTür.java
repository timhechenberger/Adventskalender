package org.example.adventskalender;

import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;
import javafx.stage.Stage;

public class AdventskalenderTür {

    private String _url;
    private String _doorTitel;

    private Stage _stage;
    private Scene _scene;

    public AdventskalenderTür(String url, String doorTitel) {
        _url = url;
        _doorTitel = doorTitel;
    }
    public String get_doorTitel() {
        return _doorTitel;
    }
    public String get_url() {
        return _url;
    }




}
