module org.example.adventskalender {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.media;


    opens org.example.adventskalender to javafx.fxml;
    exports org.example.adventskalender;
}